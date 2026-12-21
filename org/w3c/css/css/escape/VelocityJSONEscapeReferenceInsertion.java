// Please first read the full copyright statement in file COPYRIGHT.html

package org.w3c.css.css.escape;

import org.apache.commons.text.StringEscapeUtils;

/**
 * JSON escaping for json.properties, for values inside string literals:
 * quote, backslash and control characters are escaped, non-ASCII characters
 * become Unicode escapes. Java string escaping is valid JSON (unlike
 * ECMAScript escaping, it leaves the single quote alone), and numbers and
 * booleans inserted outside string literals go through unchanged.
 */
public class VelocityJSONEscapeReferenceInsertion extends VelocityEscapeReferenceInsertion {

    protected String escape(String s) {
        return StringEscapeUtils.escapeJava(s);
    }
}
