package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class zpc {
    public final nj8 a;
    public xhb b;
    public String c;
    public boolean d;
    public ud1 e;
    public f68 f;
    public ArrayList g;
    public uhb h;
    public boolean i;
    public float j;
    public final dua k = new dua(this, (byte) 12);

    public zpc(nj8 nj8Var) {
        this.a = nj8Var;
    }

    public static boolean a(db7 db7Var, long j) {
        if (db7Var != null && db7Var.k != null && j != 0 && db7Var.f1() > 0 && !db7Var.r1) {
            return true;
        }
        return false;
    }

    public final void b(int r21, defpackage.vhb r22, defpackage.db7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpc.b(int, vhb, db7):void");
    }

    public final void c() {
        xhb xhbVar;
        String t;
        PhotoViewer photoViewer = this.a.a;
        if (!this.d && (xhbVar = this.b) != null && xhbVar.f != null) {
            this.d = true;
            f68 f68Var = this.f;
            int i = -1;
            if (f68Var != null) {
                if (f68Var.getParent() == null) {
                    wl8 wl8Var = photoViewer.f0;
                    f68 f68Var2 = this.f;
                    gm8 gm8Var = photoViewer.i3;
                    if (gm8Var != null) {
                        i = wl8Var.indexOfChild(gm8Var);
                    }
                    wl8Var.addView(f68Var2, i, l3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
                }
            } else {
                f68 f68Var3 = new f68(photoViewer.f0.getContext(), (byte) 1);
                this.f = f68Var3;
                f68Var3.setEnabled(false);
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
                wl8 wl8Var2 = photoViewer.f0;
                f68 f68Var4 = this.f;
                gm8 gm8Var2 = photoViewer.i3;
                if (gm8Var2 != null) {
                    i = wl8Var2.indexOfChild(gm8Var2);
                }
                wl8Var2.addView(f68Var4, i, l3f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 0.0f));
            }
            xhb xhbVar2 = this.b;
            this.j = 0.0f;
            f();
            Context context = this.f.getContext();
            wl8 wl8Var3 = photoViewer.f0;
            cyb cybVar = photoViewer.w2;
            lp3 lp3Var = xhbVar2.f;
            if (lp3Var == null) {
                t = "";
            } else {
                t = zp3.t(lp3Var.s());
            }
            ud1 ud1Var = new ud1(context, wl8Var3, cybVar, t, new hlc(this, xhbVar2, (byte) 14));
            this.e = ud1Var;
            xhbVar2.q(0L, 0L, new en9(this, ud1Var, xhbVar2, (byte) 16));
            f68 f68Var5 = this.f;
            dua duaVar = this.k;
            f68Var5.removeCallbacks(duaVar);
            this.f.postOnAnimation(duaVar);
        }
    }

    public final void d() {
        xhb xhbVar = this.b;
        if (xhbVar != null) {
            xhbVar.r();
        }
        ud1 ud1Var = this.e;
        if (ud1Var != null) {
            ud1Var.e();
            this.e = null;
        }
        this.d = false;
        this.g = null;
        this.h = null;
        f68 f68Var = this.f;
        if (f68Var != null) {
            f68Var.removeCallbacks(this.k);
            this.f.animate().cancel();
            this.f.setAlpha(0.0f);
            this.i = false;
        }
    }

    public final void e() {
        xhb xhbVar = this.b;
        if (xhbVar != null && xhbVar.f != null) {
            if (this.d) {
                oj7.e1().edit().putBoolean("asr_video_captions", false).apply();
                d();
            } else {
                oj7.e1().edit().putBoolean("asr_video_captions", true).apply();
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
            xhb xhbVar = this.b;
            if (xhbVar != null) {
                xhbVar.p(new rd1(textPaint, (byte) 1), min * 0.96f, 2);
            }
        }
    }
}
