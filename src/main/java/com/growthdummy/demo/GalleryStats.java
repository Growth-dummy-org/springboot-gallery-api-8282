package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 5). */
public final class GalleryStats {

    private GalleryStats() {
    }

    public static int count(List<Gallery> items) {
        return items == null ? 0 : items.size();
    }
}
