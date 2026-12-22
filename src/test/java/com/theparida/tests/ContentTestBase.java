package com.theparida.tests;

import com.theparida.core.BaseTest;

// The site replaces static cards and form options after the load event.
abstract class ContentTestBase extends BaseTest {
    @Override
    protected void open(String path) {
        super.open(path);
        String section = switch (path.split("[?#]")[0]) {
            case "billing.html" -> "billing";
            case "careers.html" -> "careers";
            case "growth-roadmap.html" -> "roadmap";
            case "index.html" -> "contact";
            default -> null;
        };
        if (section != null) {
            wait.until(d -> Boolean.TRUE.equals(js("""
                return performance.getEntriesByType('resource').some(entry =>
                  new URL(entry.name).pathname === '/site-api/public/' + arguments[0] &&
                  entry.responseEnd > 0);
                """, section)));
        }
    }
}
