package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xd4 extends FrameLayout implements f16 {
    public static final int V0 = 0;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Rect E0;
    public final sd4[] F0;
    public int G0;
    public final wd4 H;
    public int H0;
    public int I;
    public int I0;
    public String J;
    public int J0;
    public boolean K;
    public int[] K0;
    public final Drawable L;
    public int[] L0;
    public final a6 M;
    public String[] M0;
    public final ee4 N;
    public float N0;
    public final od4 O;
    public final Paint O0;
    public final ie P;
    public final TextPaint P0;
    public final ArrayList Q;
    public Drawable Q0;
    public final ArrayList R;
    public final kd4 R0;
    public final ArrayList S;
    public boolean S0;
    public td4 T;
    public boolean T0;
    public xa7 U;
    public boolean U0;
    public ArrayList V;
    public ArrayList W;
    public final int a;
    public boolean a0;
    public final wie b;
    public boolean b0;
    public final cg0 c;
    public boolean c0;
    public final an d;
    public boolean d0;
    public final rd4[] e;
    public int e0;
    public final TextView[] f;
    public boolean f0;
    public int g0;
    public final boolean[] h;
    public float h0;
    public float i0;
    public float j0;
    public int k0;
    public int l0;
    public int m0;
    public final TextView n;
    public int n0;
    public int o0;
    public float p0;
    public ValueAnimator q0;
    public final TextView r;
    public float r0;
    public final TextView s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final mn w;
    public float w0;
    public final TextView x;
    public float x0;
    public final wd4 y;
    public float y0;
    public float z0;

    public xd4(int i, wie wieVar, Context context) {
        super(context);
        this.e = new rd4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.j0 = 1.0f;
        this.p0 = 1.0f;
        this.E0 = new Rect();
        this.F0 = new sd4[4];
        int i2 = 0;
        this.K0 = new int[0];
        this.L0 = new int[0];
        this.M0 = new String[0];
        this.O0 = new Paint(1);
        this.P0 = new TextPaint(1);
        this.R0 = new kd4(this, (byte) 0);
        this.a = i;
        this.b = wieVar;
        setWillNotDraw(false);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(8.0f));
        addView(cg0Var);
        int i3 = aje.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        yv7.i(textView);
        textView.setTypeface(nm.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(nm.M(3.0f));
        addView(textView);
        an anVar = new an(nm.M(16.0f), textView);
        this.d = anVar;
        anVar.setBounds(0, 0, nm.M(16.0f), nm.M(16.0f));
        int i4 = aje.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(nm.M(3.0f));
        Drawable mutate = context.getDrawable(2131232439).mutate();
        this.L = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(aje.u0(i4, wieVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        wd4 wd4Var = new wd4(i4, wieVar, context);
        this.y = wd4Var;
        wd4Var.setSingleLine(true);
        wd4Var.setEllipsize(truncateAt);
        addView(wd4Var);
        wd4 wd4Var2 = new wd4(aje.s6, wieVar, context);
        this.H = wd4Var2;
        wd4Var2.setMaxLines(2);
        wd4Var2.setEllipsize(truncateAt);
        int i5 = aje.D6;
        wd4Var2.setLinkTextColor(aje.u0(i5, wieVar));
        addView(wd4Var2);
        mn mnVar = new mn(context);
        mnVar.setCacheType(26);
        z(mnVar, 15, aje.a9);
        this.w = mnVar;
        yv7.i(mnVar);
        mnVar.setMaxLines(3);
        mnVar.setEllipsize(truncateAt);
        mnVar.setGravity(8388659);
        addView(mnVar);
        a6 a6Var = new a6(context, (byte) 15);
        this.M = a6Var;
        final ee4 ee4Var = new ee4(context, wieVar);
        this.N = ee4Var;
        ee4Var.setMonoCopier(new ld4(this));
        ee4Var.setOnLinkPressListener(new jd6(this) {
            public final xd4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                xa7 xa7Var;
                boolean b;
                String url;
                byte b2 = r3;
                xd4 xd4Var = this.b;
                switch (b2) {
                    case 0:
                        td4 td4Var = xd4Var.T;
                        if (td4Var != null && (xa7Var = xd4Var.U) != null) {
                            if (!((nt7) td4Var).Z1(xa7Var, clickableSpan)) {
                                ((nt7) xd4Var.T).u3.f(ee4Var, xd4Var.U, xd4Var.V, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(xd4Var.N);
                        return;
                    default:
                        if (xd4Var.T != null && xd4Var.U != null) {
                            ee4 ee4Var2 = ee4Var;
                            ee4Var2.performHapticFeedback(0);
                            td4 td4Var2 = xd4Var.T;
                            xa7 xa7Var2 = xd4Var.U;
                            ArrayList arrayList = xd4Var.V;
                            nt7 nt7Var = (nt7) td4Var2;
                            st7 st7Var = nt7Var.F3;
                            pt7 pt7Var = (pt7) st7Var.Z.get(st7.I1(nt7Var.q3, xa7Var2));
                            if (pt7Var != null) {
                                b = pt7Var.b();
                            } else {
                                b = st7Var.Y.b();
                            }
                            if (!b) {
                                gu7 gu7Var = nt7Var.u3;
                                st7 st7Var2 = gu7Var.a;
                                if (clickableSpan != null && st7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof k3f) {
                                        if (!gu7Var.c(xa7Var2, clickableSpan)) {
                                            gu7Var.f(ee4Var2, xa7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof gt4) {
                                        gt4 gt4Var = (gt4) clickableSpan;
                                        gu7Var.j(ee4Var2, xa7Var2, arrayList, gt4Var, gt4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof h3f) {
                                        String url2 = ((h3f) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                gu7Var.l(ee4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                gu7Var.m(ee4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                gu7Var.i(ee4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    bu1 d = gu7Var.d(ee4Var2, clickableSpan);
                                                    TLObject g2 = gu7Var.a().g2(substring);
                                                    zn1 zn1Var = new zn1(gu7Var, d, ee4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(st7Var2.getCurrentAccount());
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.username = substring;
                                                    d.b = new fv2(connectionsManager, connectionsManager.sendRequest(tLMethod, new ip0(gu7Var, g2, zn1Var, substring, connectionsManager, d, (byte) 4)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                gu7Var.k(ee4Var2, xa7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            gu7Var.l(ee4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            gu7Var.k(ee4Var2, xa7Var2, arrayList, clickableSpan, url);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ee4Var.setOnLinkLongPressListener(new jd6(this) {
            public final xd4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                xa7 xa7Var;
                boolean b;
                String url;
                byte b2 = r3;
                xd4 xd4Var = this.b;
                switch (b2) {
                    case 0:
                        td4 td4Var = xd4Var.T;
                        if (td4Var != null && (xa7Var = xd4Var.U) != null) {
                            if (!((nt7) td4Var).Z1(xa7Var, clickableSpan)) {
                                ((nt7) xd4Var.T).u3.f(ee4Var, xd4Var.U, xd4Var.V, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(xd4Var.N);
                        return;
                    default:
                        if (xd4Var.T != null && xd4Var.U != null) {
                            ee4 ee4Var2 = ee4Var;
                            ee4Var2.performHapticFeedback(0);
                            td4 td4Var2 = xd4Var.T;
                            xa7 xa7Var2 = xd4Var.U;
                            ArrayList arrayList = xd4Var.V;
                            nt7 nt7Var = (nt7) td4Var2;
                            st7 st7Var = nt7Var.F3;
                            pt7 pt7Var = (pt7) st7Var.Z.get(st7.I1(nt7Var.q3, xa7Var2));
                            if (pt7Var != null) {
                                b = pt7Var.b();
                            } else {
                                b = st7Var.Y.b();
                            }
                            if (!b) {
                                gu7 gu7Var = nt7Var.u3;
                                st7 st7Var2 = gu7Var.a;
                                if (clickableSpan != null && st7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof k3f) {
                                        if (!gu7Var.c(xa7Var2, clickableSpan)) {
                                            gu7Var.f(ee4Var2, xa7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof gt4) {
                                        gt4 gt4Var = (gt4) clickableSpan;
                                        gu7Var.j(ee4Var2, xa7Var2, arrayList, gt4Var, gt4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof h3f) {
                                        String url2 = ((h3f) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                gu7Var.l(ee4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                gu7Var.m(ee4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                gu7Var.i(ee4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    bu1 d = gu7Var.d(ee4Var2, clickableSpan);
                                                    TLObject g2 = gu7Var.a().g2(substring);
                                                    zn1 zn1Var = new zn1(gu7Var, d, ee4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(st7Var2.getCurrentAccount());
                                                    ?? tLMethod = new TLMethod();
                                                    tLMethod.username = substring;
                                                    d.b = new fv2(connectionsManager, connectionsManager.sendRequest(tLMethod, new ip0(gu7Var, g2, zn1Var, substring, connectionsManager, d, (byte) 4)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                gu7Var.k(ee4Var2, xa7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            gu7Var.l(ee4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            gu7Var.k(ee4Var2, xa7Var2, arrayList, clickableSpan, url);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ee4Var.setTextSize(1, fna.S0);
        cke.X(ee4Var, i3, wieVar);
        ee4Var.setLinkTextColor(aje.u0(i5, wieVar));
        ee4Var.setIncludeFontPadding(false);
        ee4Var.setGravity(8388659);
        yv7.i(ee4Var);
        a6Var.addView(ee4Var);
        addView(a6Var);
        int i6 = aje.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(ki6.M0(2131744895, null));
        textView4.setSingleLine(true);
        addView(textView4);
        ie ieVar = new ie((byte) 21, context, this);
        this.P = ieVar;
        od4 od4Var = new od4(context, (byte) 0);
        this.O = od4Var;
        od4Var.setHorizontalScrollBarEnabled(false);
        od4Var.setLayoutDirection(0);
        od4Var.addView(ieVar, new FrameLayout.LayoutParams(-2, -1));
        od4Var.setVisibility(4);
        od4Var.setOnScrollChangeListener(new mw(this, (byte) 1));
        addView(od4Var);
        int i7 = 0;
        while (true) {
            rd4[] rd4VarArr = this.e;
            if (i7 >= rd4VarArr.length) {
                break;
            }
            rd4 rd4Var = new rd4(context);
            rd4VarArr[i7] = rd4Var;
            rd4Var.setRoundRadius(nm.M(8.0f));
            rd4Var.getImageReceiver().n1 = (byte) 1;
            addView(rd4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 < textViewArr.length) {
                TextView pd4Var = new pd4(context);
                z(pd4Var, 12, aje.A6);
                pd4Var.setTextColor(-1);
                pd4Var.setGravity(17);
                textViewArr[i2] = pd4Var;
                addView(pd4Var);
                i2++;
            } else {
                this.P0.setTextSize(nm.M(12.0f));
                this.P0.setTypeface(nm.o());
                this.P0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(xa7 xa7Var) {
        TLRPC.Document I0 = xa7Var.I0();
        if (xa7.Y4(xa7Var.k) && I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return nm.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence F(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        so2 so2Var = new so2(2131232423, 0);
        so2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        so2Var.s = f;
        if (i != 0) {
            so2Var.y = i;
        }
        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(xa7 xa7Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document I0 = xa7Var.I0();
        if (I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList2 = I0.attributes;
            int size = arrayList2.size();
            i = 0;
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList2.get(i3);
                i3++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                    i = documentAttribute2.w;
                    i2 = documentAttribute2.h;
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i <= 0 || i2 <= 0) {
            TLRPC.Photo s = s(xa7Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (I0 != null) {
                arrayList = I0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = og4.y(arrayList, nm.b1(false), false, null, false);
            }
            if (photoSize != null) {
                i = photoSize.w;
                i2 = photoSize.h;
            }
        }
        if (i > 0 && i2 > 0) {
            return i / i2;
        }
        return 1.0f;
    }

    public static int l() {
        return nm.M(fna.S0 + 44);
    }

    public static int n() {
        if (ki6.a0) {
            return nm.M(14.0f);
        }
        return l();
    }

    public static boolean o(xa7 xa7Var) {
        if (xa7Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(xa7Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document I0 = xa7Var.I0();
        if (I0 != null && !I0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(xa7 xa7Var) {
        TLRPC.Photo photo;
        j2d j2dVar;
        TLRPC.Message message = xa7Var.k;
        if (message != null && message.rich_message != null) {
            return xa7.H1(message);
        }
        TLRPC.MessageMedia s1 = xa7.s1(message);
        if (s1 != null) {
            photo = s1.photo;
        } else {
            photo = null;
        }
        if (photo == null && s1 != null && (j2dVar = s1.webpage) != null) {
            return j2dVar.photo;
        }
        return photo;
    }

    public static int t() {
        return Math.max(11, fna.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.cg0 r13, defpackage.xa7 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd4.y(cg0, xa7, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.p0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return nm.V1(f, f2, f3);
    }

    public final void B() {
        xa7 xa7Var;
        float f;
        boolean z;
        td4 td4Var = this.T;
        if (td4Var != null && (xa7Var = this.U) != null) {
            nt7 nt7Var = (nt7) td4Var;
            st7 st7Var = nt7Var.F3;
            pt7 pt7Var = (pt7) st7Var.Z.get(st7.I1(nt7Var.q3, xa7Var));
            if (pt7Var == null) {
                pt7Var = st7Var.Y;
            }
            float f2 = pt7Var.a;
            nt7 nt7Var2 = (nt7) this.T;
            pt7 pt7Var2 = (pt7) nt7Var2.F3.a0.get(st7.I1(nt7Var2.q3, this.U));
            if (pt7Var2 != null) {
                f = pt7Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.h0 != max || this.i0 != max2) {
                this.h0 = max;
                this.i0 = max2;
                if (max >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.c0 && z != this.S0) {
                    this.S0 = z;
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.S;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ArrayList arrayList2 = this.Q;
                        if (i >= arrayList2.size()) {
                            break;
                        }
                        if (xa7.Y4(((xa7) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((cg0) arrayList2.get(i)).getImageReceiver();
                            imageReceiver.x0 = z;
                            if (z) {
                                imageReceiver.u0(false);
                            } else {
                                imageReceiver.v0();
                                m92.e((View) arrayList2.get(i));
                            }
                        }
                        i++;
                    }
                    C();
                }
                requestLayout();
                invalidate();
            }
        }
    }

    public final void C() {
        int i;
        kd4 kd4Var = this.R0;
        nm.r(kd4Var);
        if (isAttachedToWindow() && this.c0 && this.S0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.S;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.Q;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (xa7.Y4(((xa7) arrayList.get(i2)).k)) {
                    rn l = ((cg0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((pd4) this.R.get(i2)).d(nm.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                nm.i3(kd4Var, 250L);
            }
        }
    }

    public final void D(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        long j;
        h63 h63Var;
        if (this.U != null) {
            int i = this.I;
            String str = this.J;
            boolean z8 = this.K;
            v();
            if (i == this.I && TextUtils.equals(str, this.J) && z8 == this.K) {
                return;
            }
            boolean z9 = false;
            if (z8 != this.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && isAttachedToWindow() && isLaidOut() && getHeight() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            wd4 wd4Var = this.H;
            wd4 wd4Var2 = this.y;
            if (z3) {
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.u0 = this.y0;
                this.C0 = A(this.C0, this.B0);
                w();
                sd4[] sd4VarArr = this.F0;
                if (z2) {
                    sd4VarArr[0] = sd4.a(this.w);
                    sd4 a = sd4.a(this.M);
                    sd4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                sd4VarArr[2] = sd4.a(wd4Var2);
                sd4VarArr[3] = sd4.a(wd4Var);
            }
            if (wd4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wd4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                f();
            }
            g();
            if (z3 && !z4 && wd4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.A0 = z6;
            if (z3 && !z5 && wd4Var2.getVisibility() == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.D0 = z7;
            if (!z3) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.p0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.q0 = ofFloat;
            ofFloat.addUpdateListener(new nd4(this, (byte) 0));
            this.q0.addListener(new ch2(this, (byte) 26));
            if (this.A0 || this.D0) {
                z9 = true;
            }
            ValueAnimator valueAnimator2 = this.q0;
            if (z9) {
                j = 380;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            ValueAnimator valueAnimator3 = this.q0;
            if (z9) {
                h63Var = h63.f;
            } else {
                h63Var = h63.h;
            }
            valueAnimator3.setInterpolator(h63Var);
            this.q0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.J0;
        int i2 = fna.S0;
        if (i == i2) {
            return;
        }
        this.J0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, h50.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.L;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.N.setTextSize(1, fna.S0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.H.setTextSize(1, fna.S0 - 1);
    }

    public final void b(boolean z) {
        int M = nm.M(8.0f);
        rd4[] rd4VarArr = this.e;
        if (!z) {
            rd4VarArr[0].getImageReceiver().p0(M, 0, 0, M);
            rd4VarArr[1].getImageReceiver().p0(0, M, 0, 0);
            rd4VarArr[2].getImageReceiver().p0(0, 0, M, 0);
            return;
        }
        for (rd4 rd4Var : rd4VarArr) {
            rd4Var.setRoundRadius(M);
        }
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.N0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = ki6.a0;
        int width = getWidth();
        int height = getHeight();
        if (z) {
            float f5 = width;
            f = f5;
            f2 = f5 - f4;
        } else {
            f = f4;
            f2 = 0.0f;
        }
        int i = aje.xi;
        wie wieVar = this.b;
        int u0 = aje.u0(i, wieVar);
        Paint paint = this.O0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.Q0 == null) {
            Drawable mutate = getContext().getDrawable(2131232465).mutate();
            this.Q0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = ki6.M0(2131747877, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / nm.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (nm.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = nm.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float V1 = nm.V1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = V1 * f7;
        int M2 = nm.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - nm.M(8.0f));
        float f10 = M2 / f3;
        this.Q0.setBounds((int) (M - f10), (int) ((f8 - nm.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - nm.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.Q0.setAlpha(i2);
        this.Q0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.P0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + nm.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(aje.u0(aje.X5, wieVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override
    public final void e(Canvas canvas, float f) {
        this.T0 = true;
        draw(canvas);
        this.T0 = false;
    }

    public final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd4.f():void");
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<xa7> getMedia() {
        return this.S;
    }

    public xa7 getMessage() {
        return this.U;
    }

    public int getMorphHeight() {
        return Math.round(nm.Y1(this.h0, this.k0, this.l0));
    }

    public float getProgress() {
        return this.h0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(xa7 xa7Var) {
        if (xa7.Y4(xa7Var.k) && !xa7Var.t4()) {
            boolean z = fna.a;
            if (crh.e(1024) && !xa7Var.K3() && !xa7Var.D2()) {
                if (!xa7Var.z0 && !xa7Var.y0) {
                    if (xa7Var.B() && au3.q(this.a).d(xa7Var)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i() {
        ValueAnimator valueAnimator = this.q0;
        if (valueAnimator != null) {
            this.q0 = null;
            valueAnimator.cancel();
        }
        this.p0 = 1.0f;
        this.A0 = false;
        this.D0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (this.f0 && !this.T0) {
            float Y1 = nm.Y1(this.h0, nm.M(14.0f), l());
            if (ki6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, aje.h0);
            } else {
                canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, aje.h0);
            }
        }
    }

    public final void k(Canvas canvas) {
        sd4[] sd4VarArr;
        if (this.p0 < 1.0f) {
            for (sd4 sd4Var : this.F0) {
                if (sd4Var != null) {
                    Paint paint = sd4Var.d;
                    Bitmap bitmap = sd4Var.b;
                    View view = sd4Var.a;
                    if (sd4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, sd4Var.e) * 255.0f));
                        if (sd4Var.c) {
                            canvas.clipRect(0, 0, Math.max(bitmap.getWidth(), view.getWidth()), Math.max(view.getHeight(), 1));
                        }
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                        canvas.restore();
                    }
                }
            }
        }
    }

    public final float m(int i) {
        float f = this.p0;
        if (f >= 1.0f || this.F0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.c0) {
            C();
        }
        this.d.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        nm.r(this.R0);
        this.d.b();
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd4.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        float M3;
        float M4;
        mn mnVar;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        TextView[] textViewArr;
        int M5;
        int M6;
        int M7;
        int[] iArr;
        int M8;
        int M9;
        int size = View.MeasureSpec.getSize(i);
        float f = this.h0;
        if (this.a0) {
            int M10 = nm.M(40.0f);
            if (this.e0 == 2) {
                M9 = nm.M(100.0f);
            } else {
                M9 = nm.M(72.0f);
            }
            M = M9 + M10;
        } else {
            M = nm.M(25.0f);
        }
        int i9 = size - M;
        int l = (size - l()) - nm.M(14.0f);
        TextView textView = this.r;
        int ceil = (int) Math.ceil(vs8.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = nm.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(140.0f), Integer.MIN_VALUE);
        wd4 wd4Var = this.y;
        wd4Var.measure(makeMeasureSpec, 0);
        float f2 = this.u0;
        if (wd4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = nm.M(6.0f) + wd4Var.getMeasuredWidth();
        }
        this.y0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (nm.Y1(f, ss6.A(Math.round(((((fna.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.y0), ((l - ceil) - M2) - nm.M(8.0f)) / nm.V1(0.8666667f, 1.0f, this.h0))), Integer.MIN_VALUE);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.m0 = nm.M(5.0f) + nm.M(10.0f) + Math.max(nm.M(Math.round(((((fna.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.n0 = nm.M(4.0f) + nm.M(12.0f) + Math.max(nm.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        wd4 wd4Var2 = this.H;
        wd4Var2.measure(makeMeasureSpec3, 0);
        if (wd4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = nm.M(6.0f) + wd4Var2.getMeasuredHeight();
        }
        this.z0 = M4;
        float A = A(this.t0, M4);
        this.x0 = A;
        int i10 = this.n0;
        this.o0 = i10;
        this.n0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.v0 = A(this.r0, mnVar.getMeasuredHeight());
        int E = vs8.E(2.0f, nm.M(72.0f), 2);
        int M11 = nm.M(11.0f) + Math.round(this.v0) + this.m0;
        if (this.a0) {
            i3 = nm.M(94.0f);
        } else {
            i3 = 0;
        }
        this.k0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        ee4 ee4Var = this.N;
        ee4Var.measure(makeMeasureSpec4, 0);
        if (this.b0) {
            i4 = ee4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.G0 = i4;
        Layout layout = ee4Var.getLayout();
        if (layout != null && layout.getLineCount() > 10) {
            i5 = layout.getLineBottom(9);
        } else {
            i5 = this.G0;
        }
        this.H0 = i5;
        if (i5 < this.G0) {
            z = true;
        } else {
            z = false;
        }
        float A2 = A(this.s0, Math.round(nm.Y1(this.i0, i5, i6)));
        this.w0 = A2;
        int round = Math.round(A2);
        this.M.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.x;
        textView4.measure(0, 0);
        int M12 = nm.M(4.0f) + Math.max(nm.M(20.0f), textView4.getMeasuredHeight());
        if (z) {
            i7 = Math.round((1.0f - this.i0) * M12);
        } else {
            i7 = 0;
        }
        ArrayList arrayList = this.S;
        int size2 = arrayList.size();
        if (this.K0.length != size2) {
            this.K0 = new int[size2];
            this.L0 = new int[size2];
        }
        if (size2 == 0) {
            this.I0 = 0;
        } else if (size2 == 1) {
            float c = c((xa7) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / c, Math.min(nm.M(420.0f), 1.25f * f3));
            this.L0[0] = (int) Math.min(f3, c * min);
            this.I0 = (int) Math.max(min, nm.M(120.0f));
        } else {
            float f4 = l;
            this.I0 = (int) Math.min(nm.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((xa7) arrayList.get(i12));
                this.K0[i12] = i13;
                int[] iArr2 = this.L0;
                float f5 = this.I0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * c2)));
                i13 = g59.v(4.0f, this.L0[i12], i13);
                i12++;
                i11 = 1073741824;
            }
        }
        int i14 = i11;
        this.O.measure(View.MeasureSpec.makeMeasureSpec(size, i14), View.MeasureSpec.makeMeasureSpec(this.I0, i14));
        int i15 = this.n0;
        boolean z2 = this.b0;
        if (z2) {
            i8 = round + i7;
        } else {
            i8 = 0;
        }
        int i16 = i8 + i15;
        if (this.I0 > 0) {
            int i17 = round + i7;
            if (z2) {
                i15 += i17;
                M8 = nm.M(8.0f);
            } else {
                M8 = nm.M(4.0f);
            }
            i16 = M8 + i15 + this.I0;
        }
        this.l0 = ss6.e(12.0f, i16, nm.M(fna.S0 + 44));
        int M13 = nm.M(fna.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            rd4[] rd4VarArr = this.e;
            if (i18 >= rd4VarArr.length) {
                break;
            }
            int i19 = this.e0;
            if (i19 >= 3) {
                M6 = E;
            } else if (i19 == 2) {
                M6 = nm.M(48.0f);
            } else {
                M6 = nm.M(72.0f);
            }
            if (this.e0 >= 3 && i18 > 0) {
                M7 = E;
            } else {
                M7 = nm.M(72.0f);
            }
            if (i18 < this.e0) {
                if (i18 < this.L0.length && f > 0.0f) {
                    M6 = Math.round(nm.Y1(f, M6, iArr[i18]));
                    M7 = Math.round(nm.Y1(f, M7, this.I0));
                }
            }
            rd4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.f) {
            if (this.e0 == 2) {
                M5 = nm.M(40.0f);
            } else {
                M5 = nm.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(nm.Y1(f, this.k0, this.l0)));
    }

    public final boolean p(int i) {
        if (this.h0 >= 1.0f) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size() && ((cg0) arrayList.get(i)).getImageReceiver().B()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q() {
        boolean z;
        int min;
        boolean z2;
        if (!this.c0) {
            ArrayList arrayList = this.S;
            if (!arrayList.isEmpty()) {
                ?? r2 = 1;
                this.c0 = true;
                if (this.M0.length != arrayList.size()) {
                    this.M0 = new String[arrayList.size()];
                }
                boolean z3 = false;
                int i = 0;
                while (i < arrayList.size()) {
                    String[] strArr = this.M0;
                    Point point = nm.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / nm.p)) + "_" + ((int) (min * 1.34f));
                    xa7 xa7Var = (xa7) arrayList.get(i);
                    boolean h = h(xa7Var);
                    ArrayList arrayList2 = this.Q;
                    if (h) {
                        cg0 cg0Var = (cg0) arrayList2.get(i);
                        String str = this.M0[i];
                        if (this.h0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document I0 = xa7Var.I0();
                        yt5 yt5Var = null;
                        TLRPC.PhotoSize y = og4.y(I0.thumbs, nm.b1(z3), z3, null, r2);
                        TLRPC.PhotoSize y2 = og4.y(I0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                        imageReceiver.A0 = r2;
                        imageReceiver.x0 = z2;
                        imageReceiver.L(r2);
                        yt5 b = yt5.b(I0);
                        yt5 c = yt5.c(y, I0);
                        if (y2 != null && y2 != y) {
                            yt5Var = yt5.c(y2, I0);
                        }
                        imageReceiver.W(b, "g", c, str, yt5Var, rh4.q(str, "_b"), xa7Var.I1, I0.size, null, xa7Var, 0);
                        if (z2) {
                            imageReceiver.u0(false);
                        }
                    } else {
                        y((cg0) arrayList2.get(i), xa7Var, nm.b1(z3), false, this.M0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.e0 && i2 < arrayList.size(); i2++) {
                    y(this.e[i2], (xa7) arrayList.get(i2), nm.b1(false), false, this.M0[i2], true);
                }
                if (this.h0 >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.S0 = z;
                C();
            }
        }
    }

    public final void r(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (ki6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (ki6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(td4 td4Var) {
        this.T = td4Var;
    }

    public void setMessage(xa7 xa7Var) {
        x(xa7Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            sd4[] sd4VarArr = this.F0;
            if (i < sd4VarArr.length) {
                sd4 sd4Var = sd4VarArr[i];
                if (sd4Var != null) {
                    sd4Var.b.recycle();
                }
                sd4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(xa7 xa7Var, ArrayList arrayList) {
        TLObject b2;
        String str;
        int i;
        xi7 xi7Var;
        int u0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        rd4[] rd4VarArr;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        float f;
        boolean z3;
        int i3;
        String str3;
        int i4;
        boolean z4;
        boolean z5;
        xa7 xa7Var2;
        int i5;
        int i6;
        int i7;
        boolean z6;
        ArrayList arrayList4 = arrayList;
        a();
        this.U = xa7Var;
        TLRPC.Message message = xa7Var.k;
        long E0 = xa7.E0(message);
        int i8 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            b2 = gj7.w1(i9).O0(Long.valueOf(-E0));
        } else {
            b2 = gj7.w1(i9).b2(Long.valueOf(E0));
        }
        sd0 sd0Var = new sd0((wie) null);
        if (b2 instanceof tub) {
            tub tubVar = (tub) b2;
            sd0Var.o(tubVar);
            str = tubVar.title;
            i = pe2.F(tubVar);
        } else if (b2 instanceof qzc) {
            qzc qzcVar = (qzc) b2;
            sd0Var.p(qzcVar);
            str = n6f.r(qzcVar);
            i = n6f.f(qzcVar);
        } else {
            str = "";
            i = 0;
        }
        wie wieVar = this.b;
        if (i < 7) {
            u0 = aje.u0(aje.l8[i], wieVar);
        } else {
            l01 l01Var = gj7.w1(i9).K3;
            if (l01Var != null) {
                xi7Var = l01Var.g(i);
            } else {
                xi7Var = null;
            }
            if (xi7Var != null) {
                u0 = xi7Var.e(0, wieVar);
            } else {
                u0 = aje.u0(aje.l8[0], wieVar);
            }
        }
        this.g0 = u0;
        this.c.g(b2, sd0Var);
        long c = fj3.c(b2);
        int i10 = (c > 0L ? 1 : (c == 0L ? 0 : -1));
        TextView textView2 = this.n;
        an anVar = this.d;
        if (i10 != 0) {
            anVar.j(c, false);
            anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
            textView2.setCompoundDrawables(anVar, null, null, null);
        } else {
            anVar.g(null, false);
            textView2.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = xa7Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = nm.z1(str, arrayList5, wieVar)) == null) {
            charSequence = str;
        }
        textView2.setText(nz3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = ki6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = ki6.P(j);
        }
        this.r.setText(P);
        int i11 = message.views;
        if (i11 > 0) {
            str2 = ki6.S(null, i11);
        } else {
            str2 = null;
        }
        TextView textView3 = this.s;
        textView3.setText(str2);
        if (message.views > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView3.setVisibility(i2);
        this.W = arrayList4;
        boolean z7 = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(xa7Var);
        }
        this.V = arrayList4;
        ArrayList arrayList6 = this.S;
        arrayList6.clear();
        int size = arrayList4.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList4.get(i12);
            i12++;
            xa7 xa7Var3 = (xa7) obj;
            if (o(xa7Var3)) {
                arrayList6.add(xa7Var3);
            }
        }
        i();
        v();
        f();
        g();
        this.e0 = 0;
        int i13 = 0;
        while (true) {
            textViewArr = this.f;
            if (i13 >= textViewArr.length) {
                break;
            }
            pd4 pd4Var = (pd4) textViewArr[i13];
            pd4Var.c(false, false);
            pd4Var.a = null;
            this.h[i13] = false;
            i13++;
        }
        int i14 = 0;
        while (true) {
            int size2 = arrayList4.size();
            rd4VarArr = this.e;
            if (i14 >= size2 || (i7 = this.e0) >= rd4VarArr.length) {
                break;
            }
            rd4 rd4Var = rd4VarArr[i7];
            rd4Var.setImageDrawable(null);
            if (y(rd4Var, (xa7) arrayList4.get(i14), nm.M(72.0f), true, "72_72", false)) {
                textViewArr[this.e0].setText(E((xa7) arrayList4.get(i14)));
                if (xa7.Y4(((xa7) arrayList4.get(i14)).k) && !h((xa7) arrayList4.get(i14))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (rd4Var.K != z6) {
                    rd4Var.K = z6;
                    rd4Var.invalidate();
                }
                this.e0++;
            }
            i14++;
        }
        if (this.e0 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.a0 = z;
        for (int i15 = 0; i15 < rd4VarArr.length; i15++) {
            rd4 rd4Var2 = rd4VarArr[i15];
            if (i15 < this.e0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            rd4Var2.setVisibility(i6);
            if (i15 >= this.e0) {
                rd4VarArr[i15].setImageDrawable(null);
            }
        }
        if (this.e0 < 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d0 = z2;
        b(z2);
        for (int i16 = 0; i16 < textViewArr.length; i16++) {
            TextView textView4 = textViewArr[i16];
            if (i16 < this.e0 && !TextUtils.isEmpty(textView4.getText())) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            textView4.setVisibility(i5);
        }
        this.c0 = false;
        this.O.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.Q;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.R;
            if (size3 >= size4) {
                break;
            }
            rd4 rd4Var3 = new rd4(getContext());
            rd4Var3.setRoundRadius(nm.M(10.0f));
            rd4Var3.getImageReceiver().n1 = (byte) 2;
            rd4Var3.getImageReceiver().k1 = new ld4(this);
            rd4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(rd4Var3);
            ie ieVar = this.P;
            ieVar.addView(rd4Var3);
            pd4 pd4Var2 = new pd4(getContext());
            z(pd4Var2, 12, aje.A6);
            pd4Var2.setTextColor(-1);
            pd4Var2.setGravity(17);
            pd4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(pd4Var2);
            ieVar.addView(pd4Var2);
        }
        int i17 = 0;
        while (i17 < arrayList2.size()) {
            cg0 cg0Var = (cg0) arrayList2.get(i17);
            TextView textView5 = (TextView) arrayList3.get(i17);
            cg0Var.setImageDrawable(null);
            if (i17 < arrayList6.size()) {
                z3 = z7;
            } else {
                z3 = false;
            }
            if (z3) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            cg0Var.setVisibility(i3);
            if (z3) {
                str3 = E((xa7) arrayList6.get(i17));
            } else {
                str3 = null;
            }
            pd4 pd4Var3 = (pd4) textView5;
            pd4Var3.c(false, false);
            pd4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            if (z3 && h((xa7) arrayList6.get(i17))) {
                z4 = true;
            } else {
                z4 = false;
            }
            rd4 rd4Var4 = (rd4) cg0Var;
            if (z3 && xa7.Y4(((xa7) arrayList6.get(i17)).k) && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (rd4Var4.K != z5) {
                rd4Var4.K = z5;
                rd4Var4.invalidate();
            }
            if (z4) {
                xa7Var2 = (xa7) arrayList6.get(i17);
            } else {
                xa7Var2 = null;
            }
            rd4Var4.L = i9;
            if (rd4Var4.M != xa7Var2) {
                rd4Var4.M = xa7Var2;
                if (xa7Var2 == null) {
                    m92.e(rd4Var4);
                }
            }
            i17++;
            z7 = true;
        }
        nm.r(this.R0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.w.getText()));
        td4 td4Var = this.T;
        if (td4Var != null) {
            nt7 nt7Var = (nt7) td4Var;
            st7 st7Var = nt7Var.F3;
            pt7 pt7Var = (pt7) st7Var.Z.get(st7.I1(nt7Var.q3, xa7Var));
            if (pt7Var == null) {
                pt7Var = st7Var.Y;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, pt7Var.a));
            nt7 nt7Var2 = (nt7) this.T;
            pt7 pt7Var2 = (pt7) nt7Var2.F3.a0.get(st7.I1(nt7Var2.q3, xa7Var));
            if (pt7Var2 != null) {
                f = pt7Var2.a;
            } else {
                f = 0.0f;
            }
            this.i0 = Math.max(0.0f, Math.min(1.0f, f));
        }
        if (this.h0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        cke.X(textView, i2, this.b);
        textView.setIncludeFontPadding(false);
        textView.setElegantTextHeight(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            textView.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            textView.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        textView.setGravity(16);
    }
}
