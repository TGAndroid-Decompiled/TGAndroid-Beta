package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;
public final class xl9 implements wtb {
    public final Layout a;
    public final int b;
    public final int c;
    public final zl9 d;

    public xl9(zl9 zl9Var, Layout layout, int i, int i2) {
        this.d = zl9Var;
        this.a = layout;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final Layout a() {
        return this.a;
    }

    @Override
    public final Rect c() {
        return null;
    }

    @Override
    public final CharSequence getPrefix() {
        return null;
    }

    @Override
    public final int getRow() {
        return 0;
    }

    @Override
    public final CharSequence getText() {
        TL_iv.PageBlock pageBlock;
        TL_iv.PageCaption pageCaption;
        TL_iv.RichText richText;
        kl0 a1 = this.d.c.a1();
        if (a1 != null && (pageBlock = a1.b) != null && (pageCaption = pageBlock.caption) != null && (richText = pageCaption.text) != null) {
            return bt9.r(richText, null, true);
        }
        return "";
    }

    @Override
    public final int getX() {
        return this.b;
    }

    @Override
    public final int getY() {
        return this.c;
    }
}
