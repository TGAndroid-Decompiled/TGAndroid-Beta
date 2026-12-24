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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_checkUsername;
public final class xh4 extends FrameLayout implements f76 {
    public static final int V0 = 0;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Rect E0;
    public final sh4[] F0;
    public int G0;
    public final wh4 H;
    public int H0;
    public int I;
    public int I0;
    public String J;
    public int J0;
    public boolean K;
    public int[] K0;
    public final Drawable L;
    public int[] L0;
    public final b6 M;
    public String[] M0;
    public final ei4 N;
    public float N0;
    public final oh4 O;
    public final Paint O0;
    public final me P;
    public final TextPaint P0;
    public final ArrayList Q;
    public Drawable Q0;
    public final ArrayList R;
    public final kh4 R0;
    public final ArrayList S;
    public boolean S0;
    public th4 T;
    public boolean T0;
    public fi7 U;
    public boolean U0;
    public ArrayList V;
    public ArrayList W;
    public final int a;
    public boolean a0;
    public final h8c b;
    public boolean b0;
    public final yg0 c;
    public boolean c0;
    public final pn d;
    public boolean d0;
    public final rh4[] e;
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
    public final bo w;
    public float w0;
    public final TextView x;
    public float x0;
    public final wh4 y;
    public float y0;
    public float z0;

    public xh4(int i, h8c h8cVar, Context context) {
        super(context);
        this.e = new rh4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.j0 = 1.0f;
        this.p0 = 1.0f;
        this.E0 = new Rect();
        this.F0 = new sh4[4];
        int i2 = 0;
        this.K0 = new int[0];
        this.L0 = new int[0];
        this.M0 = new String[0];
        this.O0 = new Paint(1);
        this.P0 = new TextPaint(1);
        this.R0 = new kh4(this, (byte) 0);
        this.a = i;
        this.b = h8cVar;
        setWillNotDraw(false);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(8.0f));
        addView(yg0Var);
        int i3 = l8c.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        j38.i(textView);
        textView.setTypeface(cn.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(cn.M(3.0f));
        addView(textView);
        pn pnVar = new pn(cn.M(16.0f), textView);
        this.d = pnVar;
        pnVar.setBounds(0, 0, cn.M(16.0f), cn.M(16.0f));
        int i4 = l8c.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(cn.M(3.0f));
        Drawable mutate = context.getDrawable(2131232439).mutate();
        this.L = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(l8c.u0(i4, h8cVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        wh4 wh4Var = new wh4(i4, h8cVar, context);
        this.y = wh4Var;
        wh4Var.setSingleLine(true);
        wh4Var.setEllipsize(truncateAt);
        addView(wh4Var);
        wh4 wh4Var2 = new wh4(l8c.s6, h8cVar, context);
        this.H = wh4Var2;
        wh4Var2.setMaxLines(2);
        wh4Var2.setEllipsize(truncateAt);
        int i5 = l8c.D6;
        wh4Var2.setLinkTextColor(l8c.u0(i5, h8cVar));
        addView(wh4Var2);
        bo boVar = new bo(context);
        boVar.setCacheType(26);
        z(boVar, 15, l8c.a9);
        this.w = boVar;
        j38.i(boVar);
        boVar.setMaxLines(3);
        boVar.setEllipsize(truncateAt);
        boVar.setGravity(8388659);
        addView(boVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.M = b6Var;
        final ei4 ei4Var = new ei4(context, h8cVar);
        this.N = ei4Var;
        ei4Var.setMonoCopier(new lh4(this));
        ei4Var.setOnLinkPressListener(new uj6(this) {
            public final xh4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                fi7 fi7Var;
                boolean b;
                String url;
                byte b2 = r3;
                xh4 xh4Var = this.b;
                switch (b2) {
                    case 0:
                        th4 th4Var = xh4Var.T;
                        if (th4Var != null && (fi7Var = xh4Var.U) != null) {
                            if (!((x08) th4Var).Y1(fi7Var, clickableSpan)) {
                                ((x08) xh4Var.T).u3.f(ei4Var, xh4Var.U, xh4Var.V, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(xh4Var.N);
                        return;
                    default:
                        if (xh4Var.T != null && xh4Var.U != null) {
                            ei4 ei4Var2 = ei4Var;
                            ei4Var2.performHapticFeedback(0);
                            th4 th4Var2 = xh4Var.T;
                            fi7 fi7Var2 = xh4Var.U;
                            ArrayList arrayList = xh4Var.V;
                            x08 x08Var = (x08) th4Var2;
                            c18 c18Var = x08Var.F3;
                            z08 z08Var = (z08) c18Var.Z.get(c18.I1(x08Var.q3, fi7Var2));
                            if (z08Var != null) {
                                b = z08Var.b();
                            } else {
                                b = c18Var.Y.b();
                            }
                            if (!b) {
                                r18 r18Var = x08Var.u3;
                                c18 c18Var2 = r18Var.a;
                                if (clickableSpan != null && c18Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof otc) {
                                        if (!r18Var.c(fi7Var2, clickableSpan)) {
                                            r18Var.f(ei4Var2, fi7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof lx4) {
                                        lx4 lx4Var = (lx4) clickableSpan;
                                        r18Var.j(ei4Var2, fi7Var2, arrayList, lx4Var, lx4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof ltc) {
                                        String url2 = ((ltc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                r18Var.l(ei4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                r18Var.m(ei4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                r18Var.i(ei4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    xv1 d = r18Var.d(ei4Var2, clickableSpan);
                                                    TLObject f2 = r18Var.a().f2(substring);
                                                    qp1 qp1Var = new qp1(r18Var, d, ei4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c18Var2.getCurrentAccount());
                                                    TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                    tLMethod_account_checkUsername.username = substring;
                                                    d.b = new zx2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new lq0(r18Var, f2, qp1Var, substring, connectionsManager, d, (byte) 4)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                r18Var.k(ei4Var2, fi7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            r18Var.l(ei4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            r18Var.k(ei4Var2, fi7Var2, arrayList, clickableSpan, url);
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
        ei4Var.setOnLinkLongPressListener(new uj6(this) {
            public final xh4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                fi7 fi7Var;
                boolean b;
                String url;
                byte b2 = r3;
                xh4 xh4Var = this.b;
                switch (b2) {
                    case 0:
                        th4 th4Var = xh4Var.T;
                        if (th4Var != null && (fi7Var = xh4Var.U) != null) {
                            if (!((x08) th4Var).Y1(fi7Var, clickableSpan)) {
                                ((x08) xh4Var.T).u3.f(ei4Var, xh4Var.U, xh4Var.V, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(xh4Var.N);
                        return;
                    default:
                        if (xh4Var.T != null && xh4Var.U != null) {
                            ei4 ei4Var2 = ei4Var;
                            ei4Var2.performHapticFeedback(0);
                            th4 th4Var2 = xh4Var.T;
                            fi7 fi7Var2 = xh4Var.U;
                            ArrayList arrayList = xh4Var.V;
                            x08 x08Var = (x08) th4Var2;
                            c18 c18Var = x08Var.F3;
                            z08 z08Var = (z08) c18Var.Z.get(c18.I1(x08Var.q3, fi7Var2));
                            if (z08Var != null) {
                                b = z08Var.b();
                            } else {
                                b = c18Var.Y.b();
                            }
                            if (!b) {
                                r18 r18Var = x08Var.u3;
                                c18 c18Var2 = r18Var.a;
                                if (clickableSpan != null && c18Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof otc) {
                                        if (!r18Var.c(fi7Var2, clickableSpan)) {
                                            r18Var.f(ei4Var2, fi7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof lx4) {
                                        lx4 lx4Var = (lx4) clickableSpan;
                                        r18Var.j(ei4Var2, fi7Var2, arrayList, lx4Var, lx4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof ltc) {
                                        String url2 = ((ltc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                r18Var.l(ei4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                r18Var.m(ei4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                r18Var.i(ei4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    xv1 d = r18Var.d(ei4Var2, clickableSpan);
                                                    TLObject f2 = r18Var.a().f2(substring);
                                                    qp1 qp1Var = new qp1(r18Var, d, ei4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c18Var2.getCurrentAccount());
                                                    TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                    tLMethod_account_checkUsername.username = substring;
                                                    d.b = new zx2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new lq0(r18Var, f2, qp1Var, substring, connectionsManager, d, (byte) 4)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                r18Var.k(ei4Var2, fi7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            r18Var.l(ei4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            r18Var.k(ei4Var2, fi7Var2, arrayList, clickableSpan, url);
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
        ei4Var.setTextSize(1, yxa.S0);
        n9c.X(ei4Var, i3, h8cVar);
        ei4Var.setLinkTextColor(l8c.u0(i5, h8cVar));
        ei4Var.setIncludeFontPadding(false);
        ei4Var.setGravity(8388659);
        j38.i(ei4Var);
        b6Var.addView(ei4Var);
        addView(b6Var);
        int i6 = l8c.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(xo6.M0(2131744892, null));
        textView4.setSingleLine(true);
        addView(textView4);
        me meVar = new me((byte) 20, context, this);
        this.P = meVar;
        oh4 oh4Var = new oh4(context, (byte) 0);
        this.O = oh4Var;
        oh4Var.setHorizontalScrollBarEnabled(false);
        oh4Var.setLayoutDirection(0);
        oh4Var.addView(meVar, new FrameLayout.LayoutParams(-2, -1));
        oh4Var.setVisibility(4);
        oh4Var.setOnScrollChangeListener(new cx(this, (byte) 1));
        addView(oh4Var);
        int i7 = 0;
        while (true) {
            rh4[] rh4VarArr = this.e;
            if (i7 >= rh4VarArr.length) {
                break;
            }
            rh4 rh4Var = new rh4(context);
            rh4VarArr[i7] = rh4Var;
            rh4Var.setRoundRadius(cn.M(8.0f));
            rh4Var.getImageReceiver().n1 = (byte) 1;
            addView(rh4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 < textViewArr.length) {
                TextView ph4Var = new ph4(context);
                z(ph4Var, 12, l8c.A6);
                ph4Var.setTextColor(-1);
                ph4Var.setGravity(17);
                textViewArr[i2] = ph4Var;
                addView(ph4Var);
                i2++;
            } else {
                this.P0.setTextSize(cn.M(12.0f));
                this.P0.setTypeface(cn.o());
                this.P0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(fi7 fi7Var) {
        TLRPC.Document I0 = fi7Var.I0();
        if (fi7.X4(fi7Var.k) && I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return cn.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence F(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        pr2 pr2Var = new pr2(2131232423, 0);
        pr2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        pr2Var.s = f;
        if (i != 0) {
            pr2Var.y = i;
        }
        spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(fi7 fi7Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document I0 = fi7Var.I0();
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
            TLRPC.Photo s = s(fi7Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (I0 != null) {
                arrayList = I0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = ok4.y(arrayList, cn.b1(false), false, null, false);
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
        return cn.M(yxa.S0 + 44);
    }

    public static int n() {
        if (xo6.a0) {
            return cn.M(14.0f);
        }
        return l();
    }

    public static boolean o(fi7 fi7Var) {
        if (fi7Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(fi7Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document I0 = fi7Var.I0();
        if (I0 != null && !I0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(fi7 fi7Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = fi7Var.k;
        if (message != null && message.rich_message != null) {
            return fi7.G1(message);
        }
        TLRPC.MessageMedia r1 = fi7.r1(message);
        if (r1 != null) {
            photo = r1.photo;
        } else {
            photo = null;
        }
        if (photo == null && r1 != null && (webPage = r1.webpage) != null) {
            return webPage.photo;
        }
        return photo;
    }

    public static int t() {
        return Math.max(11, yxa.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.yg0 r13, defpackage.fi7 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh4.y(yg0, fi7, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.p0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return cn.V1(f, f2, f3);
    }

    public final void B() {
        fi7 fi7Var;
        float f;
        boolean z;
        th4 th4Var = this.T;
        if (th4Var != null && (fi7Var = this.U) != null) {
            x08 x08Var = (x08) th4Var;
            c18 c18Var = x08Var.F3;
            z08 z08Var = (z08) c18Var.Z.get(c18.I1(x08Var.q3, fi7Var));
            if (z08Var == null) {
                z08Var = c18Var.Y;
            }
            float f2 = z08Var.a;
            x08 x08Var2 = (x08) this.T;
            z08 z08Var2 = (z08) x08Var2.F3.a0.get(c18.I1(x08Var2.q3, this.U));
            if (z08Var2 != null) {
                f = z08Var2.a;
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
                        if (fi7.X4(((fi7) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((yg0) arrayList2.get(i)).getImageReceiver();
                            imageReceiver.x0 = z;
                            if (z) {
                                imageReceiver.v0(false);
                            } else {
                                imageReceiver.w0();
                                vb2.e((View) arrayList2.get(i));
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
        kh4 kh4Var = this.R0;
        cn.r(kh4Var);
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
                if (fi7.X4(((fi7) arrayList.get(i2)).k)) {
                    ho l = ((yg0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((ph4) this.R.get(i2)).d(cn.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                cn.h3(kh4Var, 250L);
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
        m93 m93Var;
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
            wh4 wh4Var = this.H;
            wh4 wh4Var2 = this.y;
            if (z3) {
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.u0 = this.y0;
                this.C0 = A(this.C0, this.B0);
                w();
                sh4[] sh4VarArr = this.F0;
                if (z2) {
                    sh4VarArr[0] = sh4.a(this.w);
                    sh4 a = sh4.a(this.M);
                    sh4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                sh4VarArr[2] = sh4.a(wh4Var2);
                sh4VarArr[3] = sh4.a(wh4Var);
            }
            if (wh4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wh4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                f();
            }
            g();
            if (z3 && !z4 && wh4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.A0 = z6;
            if (z3 && !z5 && wh4Var2.getVisibility() == 0) {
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
            ofFloat.addUpdateListener(new nh4(this, (byte) 0));
            this.q0.addListener(new zi2(this, (byte) 25));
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
                m93Var = m93.f;
            } else {
                m93Var = m93.h;
            }
            valueAnimator3.setInterpolator(m93Var);
            this.q0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.J0;
        int i2 = yxa.S0;
        if (i == i2) {
            return;
        }
        this.J0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, y50.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.L;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.N.setTextSize(1, yxa.S0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.H.setTextSize(1, yxa.S0 - 1);
    }

    public final void b(boolean z) {
        int M = cn.M(8.0f);
        rh4[] rh4VarArr = this.e;
        if (!z) {
            rh4VarArr[0].getImageReceiver().q0(M, 0, 0, M);
            rh4VarArr[1].getImageReceiver().q0(0, M, 0, 0);
            rh4VarArr[2].getImageReceiver().q0(0, 0, M, 0);
            return;
        }
        for (rh4 rh4Var : rh4VarArr) {
            rh4Var.setRoundRadius(M);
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
        boolean z = xo6.a0;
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
        int i = l8c.xi;
        h8c h8cVar = this.b;
        int u0 = l8c.u0(i, h8cVar);
        Paint paint = this.O0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.Q0 == null) {
            Drawable mutate = getContext().getDrawable(2131232465).mutate();
            this.Q0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = xo6.M0(2131747874, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / cn.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (cn.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = cn.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float V1 = cn.V1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = V1 * f7;
        int M2 = cn.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - cn.M(8.0f));
        float f10 = M2 / f3;
        this.Q0.setBounds((int) (M - f10), (int) ((f8 - cn.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - cn.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.Q0.setAlpha(i2);
        this.Q0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.P0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + cn.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(l8c.u0(l8c.X5, h8cVar));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh4.f():void");
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<fi7> getMedia() {
        return this.S;
    }

    public fi7 getMessage() {
        return this.U;
    }

    public int getMorphHeight() {
        return Math.round(cn.Y1(this.h0, this.k0, this.l0));
    }

    public float getProgress() {
        return this.h0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(fi7 fi7Var) {
        if (fi7.X4(fi7Var.k) && !fi7Var.s4()) {
            boolean z = yxa.a;
            if (ol6.e(1024) && !fi7Var.J3() && !fi7Var.C2()) {
                if (!fi7Var.z0 && !fi7Var.y0) {
                    if (fi7Var.B() && ix3.q(this.a).d(fi7Var)) {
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
            float Y1 = cn.Y1(this.h0, cn.M(14.0f), l());
            if (xo6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, l8c.h0);
            } else {
                canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, l8c.h0);
            }
        }
    }

    public final void k(Canvas canvas) {
        sh4[] sh4VarArr;
        if (this.p0 < 1.0f) {
            for (sh4 sh4Var : this.F0) {
                if (sh4Var != null) {
                    Paint paint = sh4Var.d;
                    Bitmap bitmap = sh4Var.b;
                    View view = sh4Var.a;
                    if (sh4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, sh4Var.e) * 255.0f));
                        if (sh4Var.c) {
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
        cn.r(this.R0);
        this.d.b();
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh4.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        float M3;
        float M4;
        bo boVar;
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
            int M10 = cn.M(40.0f);
            if (this.e0 == 2) {
                M9 = cn.M(100.0f);
            } else {
                M9 = cn.M(72.0f);
            }
            M = M9 + M10;
        } else {
            M = cn.M(25.0f);
        }
        int i9 = size - M;
        int l = (size - l()) - cn.M(14.0f);
        TextView textView = this.r;
        int ceil = (int) Math.ceil(j19.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = cn.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(140.0f), Integer.MIN_VALUE);
        wh4 wh4Var = this.y;
        wh4Var.measure(makeMeasureSpec, 0);
        float f2 = this.u0;
        if (wh4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = cn.M(6.0f) + wh4Var.getMeasuredWidth();
        }
        this.y0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (cn.Y1(f, yz6.y(Math.round(((((yxa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.y0), ((l - ceil) - M2) - cn.M(8.0f)) / cn.V1(0.8666667f, 1.0f, this.h0))), Integer.MIN_VALUE);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.m0 = cn.M(5.0f) + cn.M(10.0f) + Math.max(cn.M(Math.round(((((yxa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.n0 = cn.M(4.0f) + cn.M(12.0f) + Math.max(cn.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        wh4 wh4Var2 = this.H;
        wh4Var2.measure(makeMeasureSpec3, 0);
        if (wh4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = cn.M(6.0f) + wh4Var2.getMeasuredHeight();
        }
        this.z0 = M4;
        float A = A(this.t0, M4);
        this.x0 = A;
        int i10 = this.n0;
        this.o0 = i10;
        this.n0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.v0 = A(this.r0, boVar.getMeasuredHeight());
        int E = j19.E(2.0f, cn.M(72.0f), 2);
        int M11 = cn.M(11.0f) + Math.round(this.v0) + this.m0;
        if (this.a0) {
            i3 = cn.M(94.0f);
        } else {
            i3 = 0;
        }
        this.k0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        ei4 ei4Var = this.N;
        ei4Var.measure(makeMeasureSpec4, 0);
        if (this.b0) {
            i4 = ei4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.G0 = i4;
        Layout layout = ei4Var.getLayout();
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
        float A2 = A(this.s0, Math.round(cn.Y1(this.i0, i5, i6)));
        this.w0 = A2;
        int round = Math.round(A2);
        this.M.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.x;
        textView4.measure(0, 0);
        int M12 = cn.M(4.0f) + Math.max(cn.M(20.0f), textView4.getMeasuredHeight());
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
            float c = c((fi7) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / c, Math.min(cn.M(420.0f), 1.25f * f3));
            this.L0[0] = (int) Math.min(f3, c * min);
            this.I0 = (int) Math.max(min, cn.M(120.0f));
        } else {
            float f4 = l;
            this.I0 = (int) Math.min(cn.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((fi7) arrayList.get(i12));
                this.K0[i12] = i13;
                int[] iArr2 = this.L0;
                float f5 = this.I0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * c2)));
                i13 = dg9.w(4.0f, this.L0[i12], i13);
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
                M8 = cn.M(8.0f);
            } else {
                M8 = cn.M(4.0f);
            }
            i16 = M8 + i15 + this.I0;
        }
        this.l0 = yz6.c(12.0f, i16, cn.M(yxa.S0 + 44));
        int M13 = cn.M(yxa.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            rh4[] rh4VarArr = this.e;
            if (i18 >= rh4VarArr.length) {
                break;
            }
            int i19 = this.e0;
            if (i19 >= 3) {
                M6 = E;
            } else if (i19 == 2) {
                M6 = cn.M(48.0f);
            } else {
                M6 = cn.M(72.0f);
            }
            if (this.e0 >= 3 && i18 > 0) {
                M7 = E;
            } else {
                M7 = cn.M(72.0f);
            }
            if (i18 < this.e0) {
                if (i18 < this.L0.length && f > 0.0f) {
                    M6 = Math.round(cn.Y1(f, M6, iArr[i18]));
                    M7 = Math.round(cn.Y1(f, M7, this.I0));
                }
            }
            rh4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.f) {
            if (this.e0 == 2) {
                M5 = cn.M(40.0f);
            } else {
                M5 = cn.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(cn.Y1(f, this.k0, this.l0)));
    }

    public final boolean p(int i) {
        if (this.h0 >= 1.0f) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size() && ((yg0) arrayList.get(i)).getImageReceiver().B()) {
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
                    Point point = cn.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / cn.p)) + "_" + ((int) (min * 1.34f));
                    fi7 fi7Var = (fi7) arrayList.get(i);
                    boolean h = h(fi7Var);
                    ArrayList arrayList2 = this.Q;
                    if (h) {
                        yg0 yg0Var = (yg0) arrayList2.get(i);
                        String str = this.M0[i];
                        if (this.h0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document I0 = fi7Var.I0();
                        xz5 xz5Var = null;
                        TLRPC.PhotoSize y = ok4.y(I0.thumbs, cn.b1(z3), z3, null, r2);
                        TLRPC.PhotoSize y2 = ok4.y(I0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                        imageReceiver.A0 = r2;
                        imageReceiver.x0 = z2;
                        imageReceiver.L(r2);
                        xz5 b = xz5.b(I0);
                        xz5 c = xz5.c(y, I0);
                        if (y2 != null && y2 != y) {
                            xz5Var = xz5.c(y2, I0);
                        }
                        imageReceiver.X(b, "g", c, str, xz5Var, rl4.q(str, "_b"), fi7Var.I1, I0.size, null, fi7Var, 0);
                        if (z2) {
                            imageReceiver.v0(false);
                        }
                    } else {
                        y((yg0) arrayList2.get(i), fi7Var, cn.b1(z3), false, this.M0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.e0 && i2 < arrayList.size(); i2++) {
                    y(this.e[i2], (fi7) arrayList.get(i2), cn.b1(false), false, this.M0[i2], true);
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
        if (xo6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (xo6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(th4 th4Var) {
        this.T = th4Var;
    }

    public void setMessage(fi7 fi7Var) {
        x(fi7Var, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            sh4[] sh4VarArr = this.F0;
            if (i < sh4VarArr.length) {
                sh4 sh4Var = sh4VarArr[i];
                if (sh4Var != null) {
                    sh4Var.b.recycle();
                }
                sh4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(fi7 fi7Var, ArrayList arrayList) {
        TLObject a2;
        String str;
        int i;
        fq7 fq7Var;
        int u0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        rh4[] rh4VarArr;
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
        fi7 fi7Var2;
        int i5;
        int i6;
        int i7;
        boolean z6;
        ArrayList arrayList4 = arrayList;
        a();
        this.U = fi7Var;
        TLRPC.Message message = fi7Var.k;
        long E0 = fi7.E0(message);
        int i8 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            a2 = pq7.v1(i9).N0(Long.valueOf(-E0));
        } else {
            a2 = pq7.v1(i9).a2(Long.valueOf(E0));
        }
        le0 le0Var = new le0((h8c) null);
        if (a2 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) a2;
            le0Var.p(chat);
            str = chat.title;
            i = hh2.F(chat);
        } else if (a2 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) a2;
            le0Var.q(user);
            str = uwc.r(user);
            i = uwc.f(user);
        } else {
            str = "";
            i = 0;
        }
        h8c h8cVar = this.b;
        if (i < 7) {
            u0 = l8c.u0(l8c.l8[i], h8cVar);
        } else {
            gq7 gq7Var = pq7.v1(i9).K3;
            if (gq7Var != null) {
                fq7Var = gq7Var.d(i);
            } else {
                fq7Var = null;
            }
            if (fq7Var != null) {
                u0 = fq7Var.e(0, h8cVar);
            } else {
                u0 = l8c.u0(l8c.l8[0], h8cVar);
            }
        }
        this.g0 = u0;
        this.c.g(a2, le0Var);
        long c = km3.c(a2);
        int i10 = (c > 0L ? 1 : (c == 0L ? 0 : -1));
        TextView textView2 = this.n;
        pn pnVar = this.d;
        if (i10 != 0) {
            pnVar.j(c, false);
            pnVar.k(Integer.valueOf(l8c.u0(l8c.t9, h8cVar)));
            textView2.setCompoundDrawables(pnVar, null, null, null);
        } else {
            pnVar.g(null, false);
            textView2.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = fi7Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = cn.z1(str, arrayList5, h8cVar)) == null) {
            charSequence = str;
        }
        textView2.setText(u24.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = xo6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = xo6.P(j);
        }
        this.r.setText(P);
        int i11 = message.views;
        if (i11 > 0) {
            str2 = xo6.S(null, i11);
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
            arrayList4.add(fi7Var);
        }
        this.V = arrayList4;
        ArrayList arrayList6 = this.S;
        arrayList6.clear();
        int size = arrayList4.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList4.get(i12);
            i12++;
            fi7 fi7Var3 = (fi7) obj;
            if (o(fi7Var3)) {
                arrayList6.add(fi7Var3);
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
            ph4 ph4Var = (ph4) textViewArr[i13];
            ph4Var.c(false, false);
            ph4Var.a = null;
            this.h[i13] = false;
            i13++;
        }
        int i14 = 0;
        while (true) {
            int size2 = arrayList4.size();
            rh4VarArr = this.e;
            if (i14 >= size2 || (i7 = this.e0) >= rh4VarArr.length) {
                break;
            }
            rh4 rh4Var = rh4VarArr[i7];
            rh4Var.setImageDrawable(null);
            if (y(rh4Var, (fi7) arrayList4.get(i14), cn.M(72.0f), true, "72_72", false)) {
                textViewArr[this.e0].setText(E((fi7) arrayList4.get(i14)));
                if (fi7.X4(((fi7) arrayList4.get(i14)).k) && !h((fi7) arrayList4.get(i14))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (rh4Var.K != z6) {
                    rh4Var.K = z6;
                    rh4Var.invalidate();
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
        for (int i15 = 0; i15 < rh4VarArr.length; i15++) {
            rh4 rh4Var2 = rh4VarArr[i15];
            if (i15 < this.e0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            rh4Var2.setVisibility(i6);
            if (i15 >= this.e0) {
                rh4VarArr[i15].setImageDrawable(null);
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
            rh4 rh4Var3 = new rh4(getContext());
            rh4Var3.setRoundRadius(cn.M(10.0f));
            rh4Var3.getImageReceiver().n1 = (byte) 2;
            rh4Var3.getImageReceiver().k1 = new lh4(this);
            rh4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(rh4Var3);
            me meVar = this.P;
            meVar.addView(rh4Var3);
            ph4 ph4Var2 = new ph4(getContext());
            z(ph4Var2, 12, l8c.A6);
            ph4Var2.setTextColor(-1);
            ph4Var2.setGravity(17);
            ph4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(ph4Var2);
            meVar.addView(ph4Var2);
        }
        int i17 = 0;
        while (i17 < arrayList2.size()) {
            yg0 yg0Var = (yg0) arrayList2.get(i17);
            TextView textView5 = (TextView) arrayList3.get(i17);
            yg0Var.setImageDrawable(null);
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
            yg0Var.setVisibility(i3);
            if (z3) {
                str3 = E((fi7) arrayList6.get(i17));
            } else {
                str3 = null;
            }
            ph4 ph4Var3 = (ph4) textView5;
            ph4Var3.c(false, false);
            ph4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            if (z3 && h((fi7) arrayList6.get(i17))) {
                z4 = true;
            } else {
                z4 = false;
            }
            rh4 rh4Var4 = (rh4) yg0Var;
            if (z3 && fi7.X4(((fi7) arrayList6.get(i17)).k) && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (rh4Var4.K != z5) {
                rh4Var4.K = z5;
                rh4Var4.invalidate();
            }
            if (z4) {
                fi7Var2 = (fi7) arrayList6.get(i17);
            } else {
                fi7Var2 = null;
            }
            rh4Var4.L = i9;
            if (rh4Var4.M != fi7Var2) {
                rh4Var4.M = fi7Var2;
                if (fi7Var2 == null) {
                    vb2.e(rh4Var4);
                }
            }
            i17++;
            z7 = true;
        }
        cn.r(this.R0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.w.getText()));
        th4 th4Var = this.T;
        if (th4Var != null) {
            x08 x08Var = (x08) th4Var;
            c18 c18Var = x08Var.F3;
            z08 z08Var = (z08) c18Var.Z.get(c18.I1(x08Var.q3, fi7Var));
            if (z08Var == null) {
                z08Var = c18Var.Y;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, z08Var.a));
            x08 x08Var2 = (x08) this.T;
            z08 z08Var2 = (z08) x08Var2.F3.a0.get(c18.I1(x08Var2.q3, fi7Var));
            if (z08Var2 != null) {
                f = z08Var2.a;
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
        n9c.X(textView, i2, this.b);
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
