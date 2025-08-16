package com.login360.util;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.stereotype.Service;

@Service
public class PdfToImageConverter {

	public ByteArrayOutputStream convertPdfToImage(ByteArrayInputStream pdfStream) throws IOException {
		final PDDocument document = PDDocument.load(pdfStream);
		final PDFRenderer pdfRenderer = new PDFRenderer(document);
		final float dpi = 300.0f;
		final int pageCount = document.getNumberOfPages();
		final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		for (int pageIndex = 0; pageIndex < pageCount; pageIndex++) {
			final BufferedImage bufferedImage = pdfRenderer.renderImageWithDPI(pageIndex, dpi, ImageType.ARGB);
			ImageIO.write(bufferedImage, "PNG", outputStream);
		}
		document.close();
		return outputStream;
	}

}
