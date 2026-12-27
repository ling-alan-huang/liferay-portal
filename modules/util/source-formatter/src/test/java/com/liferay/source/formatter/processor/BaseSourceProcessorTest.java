/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.liferay.source.formatter.processor;

import com.liferay.source.formatter.SourceFormatterMessage;
import com.liferay.source.formatter.check.configuration.SourceFormatterSuppressions;
import com.liferay.source.formatter.checkstyle.util.CheckstyleLogger;

import com.puppycrawl.tools.checkstyle.DefaultConfiguration;
import com.puppycrawl.tools.checkstyle.checks.coding.EmptyStatementCheck;

import java.util.Collections;
import java.util.Set;

import org.junit.Assert;
import org.junit.Test;

/**
 * @author Alan Huang
 */
public class BaseSourceProcessorTest {

	@Test
	public void testProcessCheckstyle() throws Exception {
		DefaultConfiguration treeWalkerDefaultConfiguration =
			new DefaultConfiguration("TreeWalker");

		treeWalkerDefaultConfiguration.addChild(
			new DefaultConfiguration(EmptyStatementCheck.class.getName()));

		DefaultConfiguration checkerDefaultConfiguration =
			new DefaultConfiguration("Checker");

		checkerDefaultConfiguration.addChild(treeWalkerDefaultConfiguration);

		CheckstyleLogger checkstyleLogger = new CheckstyleLogger(null);

		JavaSourceProcessor javaSourceProcessor = new JavaSourceProcessor();

		javaSourceProcessor.setSourceFormatterSuppressions(
			new SourceFormatterSuppressions());

		Set<SourceFormatterMessage> sourceFormatterMessages =
			javaSourceProcessor.processCheckstyle(
				checkerDefaultConfiguration, checkstyleLogger,
				Collections.singletonList(
					new String[] {
						"A.java",
						"public class A {\n\tpublic void method() {\n\t\t;" +
							"\n\t}\n}"
					}));

		Assert.assertEquals(
			sourceFormatterMessages.toString(), 1,
			sourceFormatterMessages.size());

		javaSourceProcessor.processCheckstyle(
			checkerDefaultConfiguration, checkstyleLogger,
			Collections.singletonList(
				new String[] {"B.java", "public class B {\n}"}));

		Assert.assertEquals(
			sourceFormatterMessages.toString(), 1,
			sourceFormatterMessages.size());
	}

}