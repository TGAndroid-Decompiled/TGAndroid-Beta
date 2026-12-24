package defpackage;

import android.graphics.Rect;
import android.text.Layout;
import org.telegram.tgnet.tl.TL_iv;
public final class zp9 implements azb {
    public final Layout a;
    public final int b;
    public final int c;
    public final bq9 d;

    public zp9(bq9 bq9Var, Layout layout, int i, int i2) {
        this.d = bq9Var;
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
        vl0 l1 = this.d.c.l1();
        if (l1 != null && (pageBlock = l1.b) != null && (pageCaption = pageBlock.caption) != null && (richText = pageCaption.text) != null) {
            return fx9.r(richText, null, true);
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
