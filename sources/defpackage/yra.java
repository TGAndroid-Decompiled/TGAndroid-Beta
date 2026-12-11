package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class yra extends FrameLayout implements bwb {
    public final ewb E;
    public int F;
    public final ic7 G;
    public boolean H;
    public double I;
    public double J;
    public SpannableString K;
    public CharSequence L;
    public Drawable M;
    public int N;
    public pg0 a;
    public int b;
    public final lf0 c;
    public final kua d;
    public int e;
    public final TextView f;
    public boolean h;
    public zc0 n;
    public final byte r;
    public final RectF s;
    public cj6 w;
    public ki6 x;
    public final Location y;

    public yra(int i, ewb ewbVar, Context context, boolean z) {
        super(context);
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        int i4;
        float f4;
        float f5;
        int i5;
        float f6;
        float f7;
        int i6;
        float f8;
        this.s = new RectF();
        this.y = new Location("network");
        this.F = djc.t0;
        this.G = new ic7(this, (byte) 29);
        this.L = "";
        this.E = ewbVar;
        this.r = i;
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(21.0f));
        this.n = new zc0((ewb) null);
        kua kuaVar = new kua(context);
        this.d = kuaVar;
        ru7.i(kuaVar);
        kuaVar.setTextSize(16);
        hxb.W(kuaVar, jwb.G6, ewbVar);
        kuaVar.setTypeface(am.o());
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kuaVar.setGravity(i2);
        kuaVar.setScrollNonFitText(true);
        boolean z2 = jh6.a0;
        if (z) {
            if (z2) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i7 = i4 | 48;
            if (z2) {
                f4 = 0.0f;
            } else {
                f4 = 15.0f;
            }
            if (z2) {
                f5 = 15.0f;
            } else {
                f5 = 0.0f;
            }
            addView(lf0Var, b1f.d(42, 42.0f, i7, f4, 12.0f, f5, 0.0f));
            boolean z3 = jh6.a0;
            if (z3) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            int i8 = i5 | 48;
            if (z3) {
                f6 = i;
            } else {
                f6 = 73.0f;
            }
            if (z3) {
                f7 = 73.0f;
            } else {
                f7 = 16.0f;
            }
            addView(kuaVar, b1f.d(-1, 20.0f, i8, f6, 12.0f, f7, 0.0f));
            TextView textView = new TextView(context);
            this.f = textView;
            textView.setSingleLine();
            this.h = true;
            textView.setTextSize(1, 14.0f);
            hxb.X(textView, jwb.A6, ewbVar);
            if (jh6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            textView.setGravity(i6);
            boolean z4 = jh6.a0;
            int i9 = (z4 ? 5 : 3) | 48;
            if (z4) {
                f8 = i;
            } else {
                f8 = 73.0f;
            }
            addView(textView, b1f.d(-1, -2.0f, i9, f8, 33.0f, z4 ? 73.0f : i, 0.0f));
        } else {
            if (z2) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            int i10 = i3 | 48;
            if (z2) {
                f = 0.0f;
            } else {
                f = 15.0f;
            }
            if (z2) {
                f2 = 15.0f;
            } else {
                f2 = 0.0f;
            }
            addView(lf0Var, b1f.d(42, 42.0f, i10, f, 6.0f, f2, 0.0f));
            boolean z5 = jh6.a0;
            int i11 = (z5 ? 5 : 3) | 48;
            if (z5) {
                f3 = i;
            } else {
                f3 = 74.0f;
            }
            addView(kuaVar, b1f.d(-2, -2.0f, i11, f3, 17.0f, z5 ? 74.0f : i, 0.0f));
        }
        setWillNotDraw(false);
    }

    public final CharSequence a(double d, double d2) {
        yra yraVar;
        if (this.H) {
            return this.L;
        }
        if (Math.abs(this.I - d) <= 1.0E-6d && Math.abs(this.J - d2) <= 1.0E-6d && !TextUtils.isEmpty(this.L)) {
            yraVar = this;
        } else {
            this.H = true;
            yraVar = this;
            Utilities.e.b(new xra(yraVar, d, d2, (byte) 0));
        }
        return yraVar.L;
    }

    public final void b(ca7 ca7Var, Location location, boolean z) {
        String str;
        float f;
        CharSequence charSequence;
        TLRPC.Message message;
        kua kuaVar = this.d;
        lf0 lf0Var = this.c;
        ewb ewbVar = this.E;
        TextView textView = this.f;
        if (ca7Var != null && (message = ca7Var.k) != null && message.local_id == -1) {
            Drawable drawable = getResources().getDrawable(2131232565);
            hxb.x(this, drawable, jwb.cj, ewbVar, PorterDuff.Mode.MULTIPLY);
            int w0 = jwb.w0(jwb.ij, ewbVar);
            pg0 h0 = jwb.h0(am.M(42.0f), w0, w0);
            this.a = h0;
            this.b = w0;
            zo2 zo2Var = new zo2(h0, drawable);
            int M = am.M(42.0f);
            int M2 = am.M(42.0f);
            zo2Var.h = M;
            zo2Var.n = M2;
            int M3 = am.M(24.0f);
            int M4 = am.M(24.0f);
            zo2Var.e = M3;
            zo2Var.f = M4;
            lf0Var.setImageDrawable(zo2Var);
            kuaVar.l(j10.f(kuaVar, li7.s1(this.F).A1(fi3.n(ca7Var.k.peer_id), false), false, null, 0), false);
            this.h = false;
            textView.setSingleLine(false);
            String str2 = ca7Var.k.media.address;
            this.e = new StaticLayout(str2, textView.getPaint(), am.q.x - am.M(this.r + 73), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
            textView.setText(str2);
            requestLayout();
            return;
        }
        this.h = true;
        textView.setSingleLine(true);
        long a1 = ca7Var.a1();
        if (ca7.m3(ca7Var.k)) {
            a1 = ca7.C1(ca7Var.k.fwd_from.from_id);
        }
        this.F = ca7Var.K1;
        if (!TextUtils.isEmpty(ca7Var.k.media.address)) {
            str = ca7Var.k.media.address;
        } else {
            str = null;
        }
        boolean isEmpty = TextUtils.isEmpty(ca7Var.k.media.title);
        if (isEmpty) {
            this.n = null;
            int i = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
            f = 42.0f;
            int i2 = this.F;
            if (i > 0) {
                TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(a1));
                if (X1 != null) {
                    this.n = new zc0(0, X1);
                    charSequence = rjc.r(X1);
                    lf0Var.g(X1, this.n);
                } else {
                    TLRPC.GeoPoint geoPoint = ca7Var.k.media.geo;
                    charSequence = a(geoPoint.lat, geoPoint._long);
                    isEmpty = false;
                }
            } else {
                TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-a1));
                if (M0 != null) {
                    zc0 zc0Var = new zc0(M0);
                    this.n = zc0Var;
                    charSequence = M0.title;
                    lf0Var.g(M0, zc0Var);
                } else {
                    TLRPC.GeoPoint geoPoint2 = ca7Var.k.media.geo;
                    charSequence = a(geoPoint2.lat, geoPoint2._long);
                    isEmpty = false;
                }
            }
        } else {
            f = 42.0f;
            charSequence = "";
        }
        if (TextUtils.isEmpty(charSequence)) {
            if (this.K == null) {
                SpannableString spannableString = new SpannableString("dkaraush has been here");
                this.K = spannableString;
                spannableString.setSpan(new sg6(kuaVar, am.M(100.0f), 0, ewbVar), 0, this.K.length(), 33);
            }
            charSequence = this.K;
        }
        if (!isEmpty) {
            if (!TextUtils.isEmpty(ca7Var.k.media.title)) {
                charSequence = ca7Var.k.media.title;
            }
            Drawable drawable2 = getResources().getDrawable(2131232565);
            hxb.x(this, drawable2, jwb.cj, ewbVar, PorterDuff.Mode.MULTIPLY);
            int w02 = jwb.w0(jwb.ij, ewbVar);
            pg0 h02 = jwb.h0(am.M(f), w02, w02);
            this.a = h02;
            this.b = w02;
            zo2 zo2Var2 = new zo2(h02, drawable2);
            int M5 = am.M(f);
            int M6 = am.M(f);
            zo2Var2.h = M5;
            zo2Var2.n = M6;
            int M7 = am.M(24.0f);
            int M8 = am.M(24.0f);
            zo2Var2.e = M7;
            zo2Var2.f = M8;
            lf0Var.setImageDrawable(zo2Var2);
        }
        kuaVar.l(charSequence, false);
        double d = ca7Var.k.media.geo.lat;
        Location location2 = this.y;
        location2.setLatitude(d);
        location2.setLongitude(ca7Var.k.media.geo._long);
        if (location != null) {
            float distanceTo = location2.distanceTo(location);
            if (str != null) {
                textView.setText(str + " - " + jh6.y(distanceTo, 0, null));
                return;
            }
            textView.setText(jh6.y(distanceTo, 0, null));
        } else if (str != null) {
            textView.setText(str);
        } else if (!z) {
            textView.setText(jh6.M0(2131748506, null));
        } else {
            textView.setText("");
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        am.f3(this.G);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        am.r(this.G);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        boolean z;
        float abs;
        int w0;
        float f;
        cj6 cj6Var = this.w;
        if (cj6Var == null) {
            ki6 ki6Var = this.x;
            if (ki6Var != null) {
                TLRPC.Message message = ki6Var.b;
                int i3 = message.date;
                i2 = message.media.period;
                i = i3 + i2;
            } else {
                return;
            }
        } else {
            i = cj6Var.c;
            i2 = cj6Var.d;
        }
        int i4 = i;
        if (i2 == Integer.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        int currentTime = ConnectionsManager.getInstance(this.F).getCurrentTime();
        if (i4 < currentTime && !z2) {
            return;
        }
        if (z2) {
            abs = 1.0f;
        } else {
            abs = Math.abs(i4 - currentTime) / i2;
        }
        float f2 = abs;
        boolean z3 = jh6.a0;
        float f3 = 48.0f;
        float f4 = 12.0f;
        TextView textView = this.f;
        RectF rectF = this.s;
        if (z3) {
            float M = am.M(13.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M2 = am.M(f4);
            float M3 = am.M(43.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(M, M2, M3, am.M(f3));
        } else {
            float measuredWidth = getMeasuredWidth() - am.M(43.0f);
            if (textView != null) {
                f4 = 18.0f;
            }
            float M4 = am.M(f4);
            float measuredWidth2 = getMeasuredWidth() - am.M(13.0f);
            if (textView == null) {
                f3 = 42.0f;
            }
            rectF.set(measuredWidth, M4, measuredWidth2, am.M(f3));
        }
        ewb ewbVar = this.E;
        if (textView == null) {
            w0 = jwb.w0(jwb.nj, ewbVar);
        } else {
            w0 = jwb.w0(jwb.hj, ewbVar);
        }
        jwb.l2.setColor(w0);
        jwb.F2.setColor(w0);
        int alpha = jwb.l2.getAlpha();
        jwb.l2.setAlpha((int) (alpha * 0.2f));
        canvas.drawArc(rectF, -90.0f, 360.0f, false, jwb.l2);
        jwb.l2.setAlpha(alpha);
        canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, jwb.l2);
        jwb.l2.setAlpha(alpha);
        if (z2) {
            if (this.M == null) {
                this.M = getContext().getResources().getDrawable(2131231135).mutate();
            }
            if (jwb.F2.getColor() != this.N) {
                Drawable drawable = this.M;
                int color = jwb.F2.getColor();
                this.N = color;
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
            this.M.setBounds(kq1.A(2, (int) rectF.centerX(), this.M), kq1.z(2, (int) rectF.centerY(), this.M), kq1.x(2, (int) rectF.centerX(), this.M), kq1.k(2, (int) rectF.centerY(), this.M));
            this.M.draw(canvas);
            return;
        }
        String C = jh6.C(i4 - currentTime);
        float centerX = rectF.centerX() - (jwb.F2.measureText(C) / 2.0f);
        if (textView != null) {
            f = 37.0f;
        } else {
            f = 31.0f;
        }
        canvas.drawText(C, centerX, am.M(f), jwb.F2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        TextView textView = this.f;
        if (textView != null) {
            f = 66.0f;
        } else {
            f = 54.0f;
        }
        int M = am.M(f);
        if (textView != null && !this.h) {
            i3 = (-am.M(20.0f)) + this.e;
        } else {
            i3 = 0;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M + i3, 1073741824));
    }

    public void setDialog(cj6 cj6Var) {
        this.w = cj6Var;
        this.F = cj6Var.e;
        lf0 lf0Var = this.c;
        lf0Var.getImageReceiver().d = this.F;
        boolean D = fi3.D(cj6Var.a);
        int i = this.F;
        kua kuaVar = this.d;
        if (D) {
            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(cj6Var.a));
            if (X1 != null) {
                this.n.q(X1);
                kuaVar.l(px2.m(0, X1.first_name, X1.last_name), false);
                lf0Var.g(X1, this.n);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-cj6Var.a));
        if (M0 != null) {
            this.n.p(M0);
            kuaVar.l(M0.title, false);
            lf0Var.g(M0, this.n);
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        try {
            if (this.a != null && (w0 = jwb.w0(jwb.ij, this.E)) != this.b) {
                this.b = w0;
                jwb.H1(this.a, w0, false);
                jwb.H1(this.a, w0, true);
                this.a.invalidateSelf();
                lf0 lf0Var = this.c;
                if (lf0Var != null) {
                    lf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
