package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xk1 {
    public final yd2 a;
    public final ad0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final xub k;
    public boolean l;
    public boolean m;
    public final e61 n;
    public final TLObject o;
    private Path p;

    public xk1(yd2 yd2Var, TLObject[] tLObjectArr, int i) {
        int i2;
        Drawable mutate;
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = yd2Var;
        this.o = tLObjectArr[0];
        this.n = new wk1(yd2Var, yd2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new ad0[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.c[i3] = new ImageReceiver(yd2Var);
            this.c[i3].p0(yd2Var);
            this.c[i3].q0(bm.M(54.0f));
            this.b[i3] = new ad0((cyb) null);
            if (i3 < tLObjectArr.length && (tLObject = tLObjectArr[i3]) != null) {
                this.b[i3].o(tLObject);
                this.c[i3].U(tLObjectArr[i3], this.b[i3], null);
            } else {
                Paint paint = new Paint(1);
                int[] iArr = {gyb.s(gyb.u0(gyb.la, yd2Var.ic), gyb.p1(0.5f, gyb.u0(gyb.s6, yd2Var.ic)))};
                paint.setColor(iArr[0]);
                this.c[i3].g0(new sc(yd2Var, iArr, paint));
            }
        }
        if (yd2Var.O0) {
            a();
        }
        this.d.setTextSize(bm.M(11.0f));
        boolean p = ilc.h(yd2Var.d6).p();
        if (p) {
            i2 = 2131748041;
        } else {
            i2 = 2131743412;
        }
        this.e = ki6.M0(i2, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        if (p) {
            mutate = null;
        } else {
            mutate = yd2Var.getContext().getResources().getDrawable(2131231985).mutate();
        }
        this.h = mutate;
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new xub(ss9.j(i, "+"), 9.33f, bm.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return ki6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return ki6.S(null, i);
        }
        return null;
    }

    public final void a() {
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.c;
            if (i < imageReceiverArr.length) {
                imageReceiverArr[i].I();
                i++;
            } else {
                return;
            }
        }
    }

    public xk1(yd2 yd2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = yd2Var;
        this.o = tLObject;
        this.n = new wk1(yd2Var, yd2Var, (byte) 1);
        this.c = r2;
        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
        ImageReceiver[] imageReceiverArr = {imageReceiver};
        imageReceiver.p0(yd2Var);
        imageReceiverArr[0].q0(bm.M(54.0f));
        if (yd2Var.O0) {
            a();
        }
        this.b = r1;
        ad0 ad0Var = new ad0((cyb) null);
        ad0[] ad0VarArr = {ad0Var};
        ad0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, ad0VarArr[0], null);
        textPaint.setTextSize(bm.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = wlc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = ry3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = yd2Var.getContext().getResources().getDrawable(2131231979).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new xub(b(tLObject), 9.33f, bm.o());
        }
    }
}
