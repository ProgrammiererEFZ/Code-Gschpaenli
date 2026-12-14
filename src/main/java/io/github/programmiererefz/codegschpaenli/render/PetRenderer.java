// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.render;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;

/**
 * What every pet is drawn with: the per-frame animation input, a pet's nominal proportions and the overlays drawn
 * around pets in screen space (hearts, "z"s, name tags and the ball). The pets themselves are drawn by
 * {@link io.github.programmiererefz.codegschpaenli.pixel.PixelRenderer}.
 */
public final class PetRenderer {

    /** Nominal length of a pet; with {@link #UNIT_HEIGHT} it gives a pet's height for its configured size. */
    public static final double UNIT_LENGTH = 34;
    /** Nominal height of a pet, used for hit boxes and dirty regions. */
    public static final double UNIT_HEIGHT = 30;

    /** Per-frame animation input. */
    public record State(Pose pose, double time, double gaitPhase, double tilt, boolean blink, boolean happy,
                        boolean scared) {
    }

    private PetRenderer() {
    }

    // ------------------------------------------------------------------------------------------------------------
    // Overlays (drawn in screen space, unflipped)
    // ------------------------------------------------------------------------------------------------------------

    /** Floating hearts above a pet that is being petted. {@code age} runs from 0 to 1. */
    public static void paintHeart(Graphics2D g, double cx, double cy, double size, double age) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            float alpha = (float) Math.max(0, Math.min(1, 1 - age));
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
            double s = size;
            double x = cx;
            double y = cy - age * size * 2.5;
            GeneralPath h = new GeneralPath();
            h.moveTo(x, y + s * 0.35);
            h.curveTo(x - s * 0.1, y + s * 0.1, x - s * 0.6, y - s * 0.05, x - s * 0.5, y - s * 0.3);
            h.curveTo(x - s * 0.4, y - s * 0.55, x - s * 0.05, y - s * 0.5, x, y - s * 0.25);
            h.curveTo(x + s * 0.05, y - s * 0.5, x + s * 0.4, y - s * 0.55, x + s * 0.5, y - s * 0.3);
            h.curveTo(x + s * 0.6, y - s * 0.05, x + s * 0.1, y + s * 0.1, x, y + s * 0.35);
            h.closePath();
            g2.setColor(new Color(0xE8475F));
            g2.fill(h);
            g2.setColor(new Color(0x9E2236));
            g2.setStroke(new BasicStroke((float) Math.max(1, s * 0.08)));
            g2.draw(h);
        } finally {
            g2.dispose();
        }
    }

    /** Little "z" letters drifting up from a sleeping pet. */
    public static void paintZzz(Graphics2D g, double x, double y, double size, double time, Color color) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            for (int i = 0; i < 3; i++) {
                double t = (time * 0.45 + i / 3.0) % 1.0;
                float alpha = (float) (Math.sin(t * Math.PI));
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, Math.max(0, alpha)));
                g2.setColor(color);
                float fs = (float) (size * (0.55 + t * 0.5));
                g2.setFont(g2.getFont().deriveFont(Font.BOLD, fs));
                g2.drawString("z", (float) (x + t * size * 1.2), (float) (y - t * size * 2.2));
            }
        } finally {
            g2.dispose();
        }
    }

    /** A small rounded name tag. */
    public static void paintNameTag(Graphics2D g, String name, double cx, double bottomY, Color bg, Color fg) {
        if (name == null || name.isBlank()) return;
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            Font f = g2.getFont().deriveFont(Font.PLAIN, Math.max(9f, g2.getFont().getSize2D() - 2f));
            g2.setFont(f);
            FontMetrics fm = g2.getFontMetrics();
            int w = fm.stringWidth(name) + 8;
            int h = fm.getHeight();
            int x = (int) Math.round(cx - w / 2.0);
            int y = (int) Math.round(bottomY - h);
            g2.setColor(bg);
            g2.fillRoundRect(x, y, w, h, h, h);
            g2.setColor(fg);
            g2.drawString(name, x + 4, y + fm.getAscent());
        } finally {
            g2.dispose();
        }
    }

    /** A ball for pets to chase. */
    public static void paintBall(Graphics2D g, double cx, double cy, double r, double spin) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Ellipse2D ball = new Ellipse2D.Double(cx - r, cy - r, 2 * r, 2 * r);
            g2.setColor(new Color(0xE5484D));
            g2.fill(ball);
            g2.clip(ball);
            g2.setColor(new Color(0xFFD6D6));
            g2.setStroke(new BasicStroke((float) (r * 0.35)));
            double off = Math.sin(spin) * r * 0.8;
            g2.draw(new Ellipse2D.Double(cx - r * 0.35 + off, cy - r * 1.3, r * 0.7, r * 2.6));
            g2.setClip(null);
            g2.setColor(new Color(0x8C1D22));
            g2.setStroke(new BasicStroke((float) Math.max(1, r * 0.18)));
            g2.draw(ball);
        } finally {
            g2.dispose();
        }
    }
}
