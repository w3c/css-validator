// Please first read the full copyright statement in file COPYRIGHT.html

package org.w3c.css.css.escape;

import org.w3c.css.util.Messages;

/**
 * HTML escaping for xhtml.properties.
 * Also available to the template as $html, for $html.message(...).
 */
public class VelocityHTMLEscapeReferenceInsertion extends VelocityEscapeReferenceInsertion {

    protected String escape(String s) {
        return Messages.escapeString(s);
    }

    /**
     * Template helper: a validator message, escaped, with its curly-quoted
     * literals rendered as code.
     */
    public Object message(Object text) {
        return (text == null) ? null :
                markup(Messages.replaceCurlyQuotesWithHtmlCodeTags(escape(text.toString())));
    }
}
