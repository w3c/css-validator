// Please first read the full copyright statement in file COPYRIGHT.html

package org.w3c.css.css.escape;

import org.apache.velocity.app.event.ReferenceInsertionEventHandler;
import org.apache.velocity.context.Context;

/**
 * Escape-by-default for the Velocity reports: every value a template inserts
 * is escaped for the syntax of the output format, see {@link #escape(String)},
 * except values that are already in that syntax, wrapped with
 * {@link #markup(String)}: the message catalog strings.
 * StyleSheetGenerator attaches one subclass to the context of each
 * HTML, XML and JSON report; the plain text formats get none.
 */
public abstract class VelocityEscapeReferenceInsertion implements ReferenceInsertionEventHandler {

    /**
     * A string already in the output syntax, that must not be escaped again.
     */
    public static final class Markup {
        private final String markup;

        private Markup(String markup) {
            this.markup = markup;
        }

        public boolean isEmpty() {
            return markup.isEmpty();
        }

        public String toString() {
            return markup;
        }
    }

    public static Object markup(String markup) {
        return (markup == null) ? null : new Markup(markup);
    }

    /**
     * @param s the raw value, never null
     * @return the value escaped for the output syntax
     */
    protected abstract String escape(String s);

    public Object referenceInsert(Context context, String reference, Object value) {
        if ((value == null) || (value instanceof Markup)) {
            return value;
        }
        return escape(value.toString());
    }
}
