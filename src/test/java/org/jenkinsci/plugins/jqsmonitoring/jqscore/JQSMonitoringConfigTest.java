package org.jenkinsci.plugins.jqsmonitoring.jqscore;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;
import org.htmlunit.html.DomElement;
import org.htmlunit.html.HtmlInput;
import org.htmlunit.html.HtmlPage;
import org.junit.jupiter.api.Test;
import org.jvnet.hudson.test.JenkinsRule;
import org.jvnet.hudson.test.junit.jupiter.WithJenkins;

@WithJenkins
class JQSMonitoringConfigTest {

    @Test
    void configPageAvoidsInlineJavaScriptAndUpdatesRangeLabels(final JenkinsRule j) throws Exception {
        try (JenkinsRule.WebClient wc = j.createWebClient()) {
            HtmlPage page = wc.goTo("jqs-monitoring/config");

            List<DomElement> inlineScripts = page.getByXPath("//script[not(@src) and normalize-space(.) != '']");
            assertThat("No non-empty inline <script> blocks should be rendered", inlineScripts, is(empty()));

            List<DomElement> inlineHandlers = page.getByXPath("//*[@onchange]");
            assertThat("No inline onchange attributes should be present", inlineHandlers, is(empty()));

            HtmlInput widthInput = page.getElementByName("histwidth");
            assertThat(widthInput, notNullValue());
            widthInput.setValue("42");
            widthInput.fireEvent("change");
            assertThat(page.getHtmlElementById("wrange").getTextContent().trim(), is("42"));

            HtmlInput heightInput = page.getElementByName("histheight");
            assertThat(heightInput, notNullValue());
            heightInput.setValue("600");
            heightInput.fireEvent("change");
            assertThat(page.getHtmlElementById("hrange").getTextContent().trim(), is("600"));
        }
    }
}
