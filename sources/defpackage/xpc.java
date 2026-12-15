package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class xpc {
    public final lj8 a;
    public vhb b;
    public String c;
    public boolean d;
    public ud1 e;
    public d68 f;
    public ArrayList g;
    public shb h;
    public boolean i;
    public float j;
    public final bua k = new bua(this, (byte) 12);

    public xpc(lj8 lj8Var) {
        this.a = lj8Var;
    }

    public static boolean a(bb7 bb7Var, long j) {
        if (bb7Var != null && bb7Var.k != null && j != 0 && bb7Var.f1() > 0 && !bb7Var.r1) {
            return true;
        }
        return false;
    }

    public final void b(int r21, defpackage.thb r22, defpackage.bb7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xpc.b(int, thb, bb7):void");
    }

    public final void c() {
        vhb vhbVar;
        String t;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (vhbVar = this.b) != null && vhbVar.f != null) {
            this.d = true;
            d68 d68Var = this.f;
            int i = -1;
            if (d68Var != null) {
                if (d68Var.getParent() == null) {
                    ul8 ul8Var = photoViewer.f0;
                    d68 d68Var2 = this.f;
                    em8 em8Var = photoViewer.i3;
                    if (em8Var != null) {
                        i = ul8Var.indexOfChild(em8Var);
                    }
                    ul8Var.addView(d68Var2, i, j3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                d68 d68Var3 = new d68(photoViewer.f0.getContext(), (byte) 1);
                this.f = d68Var3;
                d68Var3.setEnabled(false);
                this.f.setFocusable(false);
                this.f.setClickable(false);
                this.f.setBackgroundColor(0);
                this.f.setTextSize(1, 16.0f);
                this.f.setTypeface(bm.o());
                this.f.setGravity(17);
                this.f.setTextAlignment(4);
                this.f.setHorizontallyScrolling(false);
                this.f.setMaxLines(3);
                this.f.setBreakStrategy(2);
                this.f.setHyphenationFrequency(0);
                this.f.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
                this.f.setFrameColor(2130706432);
                this.f.setTextColor(-1);
                this.f.setTallFrame(true);
                this.f.setAlpha(0.0f);
                this.f.setImportantForAccessibility(2);
                ul8 ul8Var2 = photoViewer.f0;
                d68 d68Var4 = this.f;
                em8 em8Var2 = photoViewer.i3;
                if (em8Var2 != null) {
                    i = ul8Var2.indexOfChild(em8Var2);
                }
                ul8Var2.addView(d68Var4, i, j3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            vhb vhbVar2 = this.b;
            this.j = 0.0f;
            f();
            Context context = this.f.getContext();
            ul8 ul8Var3 = photoViewer.f0;
            ayb aybVar = photoViewer.w2;
            lp3 lp3Var = vhbVar2.f;
            if (lp3Var == null) {
                t = "";
            } else {
                t = zp3.t(lp3Var.s());
            }
            ud1 ud1Var = new ud1(context, ul8Var3, aybVar, t, new flc(this, vhbVar2, (byte) 14));
            this.e = ud1Var;
            vhbVar2.q(0L, 0L, new cn9(this, ud1Var, vhbVar2, (byte) 16));
            d68 d68Var5 = this.f;
            bua buaVar = this.k;
            d68Var5.removeCallbacks(buaVar);
            this.f.postOnAnimation(buaVar);
        }
    }

    public final void d() {
        vhb vhbVar = this.b;
        if (vhbVar != null) {
            vhbVar.r();
        }
        ud1 ud1Var = this.e;
        if (ud1Var != null) {
            ud1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        d68 d68Var = this.f;
        if (d68Var != null) {
            d68Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void e() {
        vhb vhbVar = this.b;
        if (vhbVar != null && vhbVar.f != null) {
            if (this.d) {
                mj7.e1().edit().putBoolean("asr_video_captions", false).apply();
                d();
            } else {
                mj7.e1().edit().putBoolean("asr_video_captions", true).apply();
                c();
            }
            this.a.a();
        }
    }

    public final void f() {
        int i;
        PhotoViewer photoViewer = this.a.a;
        if (photoViewer.f0.getWidth() > 0) {
            i = photoViewer.f0.getWidth();
        } else {
            i = bm.q.x;
        }
        float min = (Math.min(i - bm.M(32.0f), bm.M(460.0f)) - this.f.getPaddingLeft()) - this.f.getPaddingRight();
        if (min != this.j && min > 0.0f) {
            this.j = min;
            this.f.setMaxWidth(this.f.getPaddingRight() + this.f.getPaddingLeft() + ((int) Math.ceil(min)));
            TextPaint textPaint = new TextPaint(this.f.getPaint());
            vhb vhbVar = this.b;
            if (vhbVar != null) {
                vhbVar.p(new rd1(textPaint, (byte) 1), min * 0.96f, 2);
            }
        }
    }
}
