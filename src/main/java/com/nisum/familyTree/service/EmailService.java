package com.nisum.familyTree.service;

import com.nisum.familyTree.dto.EmailDto;
import com.nisum.familyTree.util.EmailUtil;
import com.nisum.familyTree.util.ExceptionUtil;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.MimetypesFileTypeMap;
import javax.mail.MessagingException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.util.ByteArrayDataSource;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service("emailService")
public class EmailService {

	private JavaMailSender mailSender;
	private EmailUtil emailUtil;

	@Autowired
	public EmailService(JavaMailSender mailSender,EmailUtil emailUtil) {

		this.mailSender = mailSender;
		this.emailUtil=emailUtil;
	}

	public void prepareAndSend(EmailDto emailDto)
	{
		SimpleMailMessage registrationEmail = new SimpleMailMessage();
		registrationEmail.setTo(emailDto.getToEmailAddress());
		registrationEmail.setSubject(emailDto.getSubject());
		String content = emailUtil.build(emailDto.getMailTemplate(),emailDto.getContext());
		registrationEmail.setText(content);
		try {
			registrationEmail.setFrom(new InternetAddress(emailDto.getFromEmailAddress(),emailDto.getFromName()).toString());
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		sendEmail(registrationEmail);
	}

	public void prepareAndSendFeedBack(EmailDto emailDto)
	{
		SimpleMailMessage registrationEmail = new SimpleMailMessage();
		registrationEmail.setTo(emailDto.getToEmailAddress().split(","));
		registrationEmail.setCc(emailDto.getCc());
		registrationEmail.setSubject(emailDto.getSubject());
		String content =emailDto.getMailTemplate();// emailUtil.build(emailDto.getMailTemplate(),emailDto.getContext());

		registrationEmail.setText(content);
		try {
			registrationEmail.setFrom(new InternetAddress(emailDto.getFromEmailAddress(),emailDto.getFromName()).toString());
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		addResourcesInMessage(registrationEmail);
	}

	private void sendEmail(SimpleMailMessage email) {
		try {
			MimeMessage message=mailSender.createMimeMessage();
			message.setSubject(email.getSubject());
			MimeMessageHelper helper;
			helper = new MimeMessageHelper(message, true);
			helper.setFrom(email.getFrom());
			helper.setTo(email.getTo());
			helper.setText(email.getText(), true);
			mailSender.send(message);
		}
		catch (MessagingException ex) {
			Logger.getLogger(EmailService.class.getName()).log(Level.SEVERE, null, ex);
		}
	}


	private void addResourcesInMessage(SimpleMailMessage email) {
		try {
			final Document document = Jsoup.parse(email.getText());

			final List<String> resources = new ArrayList<>();
			//final List<String> dataSource = new ArrayList<>();
			MimeMessage message = mailSender.createMimeMessage();
			message.setSubject(email.getSubject());
			MimeMessageHelper helper;
			helper = new MimeMessageHelper(message, true);
			helper.setFrom(email.getFrom());
			//String[] to=
			//String [] items = email.getTo().split(",");
			//InternetAddress[] address = { new InternetAddress(email.getTo().toString())};
			helper.setTo(email.getTo());
			helper.setCc(email.getCc());

			final Elements imageElements = document.getElementsByTag("img");
			resources.addAll(imageElements.stream()
					.filter(imageElement -> imageElement.hasAttr("src"))
					.map(imageElement -> {
						int i = 0;
						final String src = imageElement.attr("src");
						imageElement.attr("src", "cid:" + "image" + i++);
						//dataSource.add(src);
						return src;
					})
					.collect(Collectors.toList()));

			final String html = document.html();
			helper.setText(html, true);
			for (final String res : resources) {
				final FileSystemResource templateResource = new FileSystemResource(new File(res));
				int i = 0;
				helper.getMimeMultipart().addBodyPart(addAttachment("image" + i++, res));
			}

			//helper.setText(html, true);
			mailSender.send(message);
		}
		catch (MessagingException ex) {
			Logger.getLogger(EmailService.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	private MimeBodyPart addAttachment(final String fileName, final String fileContent) throws MessagingException {

		if (fileName == null || fileContent == null) {
			return null;
		}
		String[] strings = fileContent.split(",");
		String extension;
		switch (strings[0]) {//check image's extension
			case "data:image/jpeg;base64":
				extension = "jpeg";
				break;
			case "data:image/png;base64":
				extension = "png";
				break;
			case "data:image/jpg;base64":
				extension = "jpg";
				break;
			case "data:image/bmp;base64":
				extension = "bmp";
				break;
			default://should write cases for more images types
				extension = "jpg";
				break;
		}
		//LOG.debug("addAttachment()");

		MimeBodyPart filePart = new MimeBodyPart();

		//String data = fileContent;
		byte[] imgBytes = Base64.getDecoder().decode(strings[1]);
		DataSource ds;
		ds = new ByteArrayDataSource(imgBytes, "image/*");

		// "image/*"
		filePart.setDataHandler(new DataHandler(ds));
		filePart.setFileName(fileName+"." + extension);

		//LOG.debug("addAttachment success !");

		return filePart;

	}
}
