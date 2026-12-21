// Please first read the full copyright statement in file COPYRIGHT.html

package org.w3c.css.css.escape;

import org.apache.commons.text.StringEscapeUtils;

import java.util.regex.Pattern;

/**
 * XML 1.0 escaping for soap12.properties, ucn.properties and xml.properties:
 * markup characters are escaped, characters not allowed in XML 1.0 are
 * removed. Valid in element content and in attribute values.
 * Also available to the templates as $xml, for $xml.comment(...).
 */
public class VelocityXMLEscapeReferenceInsertion extends VelocityEscapeReferenceInsertion {

    private static final Pattern NOT_XML10 =
            Pattern.compile("[^\\t\\n\\r\\x{20}-\\x{D7FF}\\x{E000}-\\x{FFFD}\\x{10000}-\\x{10FFFF}]");

    protected String escape(String s) {
        return StringEscapeUtils.escapeXml10(s);
    }

    /**
     * Template helper: a value inside an XML comment, where nothing is
     * decoded, so not escaped, but where "--" is not allowed.
     */
    public Object comment(Object text) {
        if (text == null) {
            return null;
        }
        String s = NOT_XML10.matcher(text.toString()).replaceAll("").replaceAll("-(?=-)", "- ");
        return markup(s.endsWith("-") ? s + ' ' : s);
    }
}
