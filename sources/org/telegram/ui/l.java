package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.IntEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import android.text.style.URLSpan;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class l extends gm5 implements ss7 {
    public static Paint A1;
    public static Paint B1;
    public static Paint C1;
    public static Paint D1;
    public static Paint E1;
    public static Paint G1;
    public static TextPaint l1;
    public static TextPaint m1;
    public static TextPaint n1;
    public static TextPaint o1;
    public static TextPaint p1;
    public static TextPaint q1;
    public static TextPaint r1;
    public static TextPaint s1;
    public static Paint t1;
    public static Paint u1;
    public static Paint v1;
    public static Paint w1;
    public static Paint x1;
    public static Paint y1;
    public static Paint z1;
    public final Paint A0;
    public final Paint B0;
    public final Paint C0;
    public boolean D0;
    public final Paint E0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout F0;
    public TextView G0;
    public Rect H0;
    public n7g I0;
    public n7g J0;
    public int K0;
    public int L0;
    public int M0;
    public final boolean N;
    public int N0;
    public final wx O;
    public boolean O0;
    public Activity P;
    public fx P0;
    public org.telegram.ui.ActionBar.e Q;
    public fx Q0;
    public final ArrayList R;
    public fv R0;
    public View S;
    public int S0;
    public FrameLayout T;
    public ate T0;
    public TextureView U;
    public ate U0;
    public ny V;
    public mj8 V0;
    public WebChromeClient.CustomViewCallback W;
    public final ep W0;
    public WindowInsets X;
    public final ke[] X0;
    public boolean Y;
    public boolean Y0;
    public boolean Z;
    public s56 Z0;
    public boolean a0;
    public rg7 a1;
    public int b0;
    public int b1;
    public int c0;
    public ValueAnimator c1;
    public byte d0;
    public float d1;
    public Runnable e0;
    public final tm e1;
    public long f0;
    public final tm f1;
    public final DecelerateInterpolator g0;
    public final ArrayList h0;
    public WindowManager.LayoutParams i0;
    public ArticleViewer$WindowView j0;
    public a k0;
    public gv l0;
    public ib m0;
    public ku n0;
    public sy0 o0;
    public Paint p0;
    public Drawable q0;
    public Paint r0;
    public boolean s0;
    public float t0;
    public c6 u0;
    public ImageView v0;
    public ImageView w0;
    public xo x0;
    public k[] y0;
    public AnimatorSet z0;
    public static final HashSet g1 = new HashSet();
    public static volatile l h1 = null;
    public static final b i1 = new gp("innerTranslationX", (byte) 0);
    public static final TextPaint j1 = new TextPaint(1);
    public static final rx k1 = new rx();
    public static final WeakHashMap F1 = new WeakHashMap();

    public l(org.telegram.ui.ActionBar.e eVar) {
        this.R = new ArrayList();
        this.c0 = 1;
        this.g0 = new DecelerateInterpolator(1.5f);
        this.h0 = new ArrayList();
        this.A0 = new Paint();
        this.B0 = new Paint();
        this.C0 = new Paint();
        this.E0 = new Paint();
        this.O0 = false;
        this.P0 = null;
        this.Q0 = null;
        this.W0 = new ep(new int[]{ws7.r, ws7.s});
        this.X0 = new ke[2];
        this.b1 = -1;
        ku kuVar = new ku(this, (byte) 1);
        t43 t43Var = t43.h;
        this.e1 = new tm(kuVar, 320L, t43Var);
        this.f1 = new tm(new ku(this, (byte) 4), 320L, t43Var);
        this.N = true;
        this.O = new wx(this, eVar);
        W(eVar.getParentActivity(), eVar);
    }

    public static int A(urc urcVar) {
        if (urcVar instanceof jsc) {
            return A(urcVar.parentRichText) | 4;
        }
        if (urcVar instanceof msc) {
            return A(urcVar.parentRichText) | 2;
        }
        if (urcVar instanceof asc) {
            return A(urcVar.parentRichText) | 1;
        }
        if (urcVar instanceof ysc) {
            return A(urcVar.parentRichText) | 16;
        }
        if (urcVar instanceof usc) {
            return A(urcVar.parentRichText) | 32;
        }
        if (urcVar instanceof hsc) {
            return A(urcVar.parentRichText) | 8;
        }
        if (urcVar instanceof rsc) {
            return A(urcVar.parentRichText) | 8;
        }
        if (urcVar instanceof zsc) {
            int i = (((zsc) urcVar).webpage_id > 0L ? 1 : (((zsc) urcVar).webpage_id == 0L ? 0 : -1));
            urc urcVar2 = urcVar.parentRichText;
            if (i != 0) {
                return A(urcVar2) | 512;
            }
            return A(urcVar2) | 8;
        } else if (urcVar instanceof vsc) {
            return A(urcVar.parentRichText) | 128;
        } else {
            if (urcVar instanceof wsc) {
                return A(urcVar.parentRichText) | 256;
            }
            if (urcVar instanceof nsc) {
                return A(urcVar.parentRichText) | 64;
            }
            if (urcVar != null) {
                return A(urcVar.parentRichText);
            }
            return 0;
        }
    }

    public static android.text.TextPaint B(defpackage.gm5 r21, defpackage.urc r22, defpackage.urc r23, defpackage.wjc r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.B(gm5, urc, urc, wjc):android.text.TextPaint");
    }

    public static String C(urc urcVar) {
        if (urcVar instanceof jsc) {
            return C(((jsc) urcVar).text);
        }
        if (urcVar instanceof msc) {
            return C(((msc) urcVar).text);
        }
        if (urcVar instanceof asc) {
            return C(((asc) urcVar).text);
        }
        if (urcVar instanceof ysc) {
            return C(((ysc) urcVar).text);
        }
        if (urcVar instanceof usc) {
            return C(((usc) urcVar).text);
        }
        if (urcVar instanceof hsc) {
            return ((hsc) urcVar).email;
        }
        if (urcVar instanceof zsc) {
            return ((zsc) urcVar).url;
        }
        if (urcVar instanceof rsc) {
            return ((rsc) urcVar).phone;
        }
        return null;
    }

    public static boolean F() {
        if (h1 != null) {
            return true;
        }
        return false;
    }

    public static boolean H(wjc wjcVar) {
        if (!(wjcVar instanceof wkc) && !(wjcVar instanceof xkc) && !(wjcVar instanceof ykc) && !(wjcVar instanceof zkc) && !(wjcVar instanceof alc) && !(wjcVar instanceof blc)) {
            return false;
        }
        return true;
    }

    public static boolean I(wjc wjcVar) {
        if (!(wjcVar instanceof zx) && !(wjcVar instanceof cy)) {
            return false;
        }
        return true;
    }

    public static WindowInsets J(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public static boolean M(xx xxVar) {
        boolean z;
        wjc w = w(xxVar.a);
        if (w instanceof mkc) {
            mkc mkcVar = (mkc) w;
            if (!mkcVar.open) {
                mkcVar.open = true;
                return true;
            }
        } else if (w instanceof xx) {
            xx xxVar2 = (xx) w;
            wjc w2 = w(xxVar2.b);
            if (w2 instanceof mkc) {
                mkc mkcVar2 = (mkc) w2;
                if (!mkcVar2.open) {
                    mkcVar2.open = true;
                    z = true;
                    if (!M(xxVar2) || z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!M(xxVar2)) {
            }
            return true;
        }
        return false;
    }

    public static void R(gm5 gm5Var) {
        if (gm5Var.b != null || gm5Var.f != null) {
            View view = gm5Var.f;
            gm5Var.c.e(true);
            gm5Var.b = null;
            gm5Var.d = null;
            gm5Var.f = null;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public static void c(String str, int i, FrameLayout frameLayout, wx wxVar, wue wueVar) {
        String r = ww0.r(str);
        long e = zhf.h(i).e();
        hba.B(i).q0(fba.a(e, r));
        fac facVar = new fac();
        ?? tLObject = new TLObject();
        facVar.peer_id = tLObject;
        tLObject.user_id = e;
        ?? tLObject2 = new TLObject();
        facVar.from_id = tLObject2;
        tLObject2.user_id = e;
        facVar.message = r;
        mfc mfcVar = new mfc();
        facVar.media = mfcVar;
        mfcVar.webpage = new tcd();
        tcd tcdVar = facVar.media.webpage;
        tcdVar.url = r;
        tcdVar.display_url = r;
        ws7.f(i).k(ws7.J1, new z77(i, facVar, false, false));
        new j41(frameLayout, wueVar).Q(2131624202, 36, pm.S2(rf6.M0(2131742249, null), -1, 0, new uu(wxVar, e, (byte) 0), null)).k(true);
    }

    public static void e0(gm5 gm5Var) {
        TextPaint textPaint = r1;
        if (textPaint != null) {
            textPaint.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint2 = s1;
        if (textPaint2 != null) {
            textPaint2.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint3 = l1;
        if (textPaint3 != null) {
            textPaint3.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint4 = n1;
        if (textPaint4 != null) {
            textPaint4.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint5 = o1;
        if (textPaint5 != null) {
            textPaint5.setColor(-1);
        }
        TextPaint textPaint6 = p1;
        if (textPaint6 != null) {
            textPaint6.setColor(ave.v0(null, ave.A6, false));
        }
        TextPaint textPaint7 = q1;
        if (textPaint7 != null) {
            textPaint7.setColor(ave.v0(null, ave.s6, false));
        }
        TextPaint textPaint8 = m1;
        if (textPaint8 != null) {
            textPaint8.setColor(ave.v0(null, ave.s6, false));
        }
        o(gm5Var, true);
        rx rxVar = k1;
        rx.a(gm5Var, rxVar.d);
        rx.a(gm5Var, rxVar.e);
        rx.a(gm5Var, rxVar.g);
        rx.a(gm5Var, rxVar.f);
        rx.a(gm5Var, rxVar.h);
        rx.a(gm5Var, rxVar.i);
        rx.a(gm5Var, rxVar.j);
        rx.a(gm5Var, rxVar.k);
        rx.a(gm5Var, rxVar.l);
        rx.a(gm5Var, rxVar.m);
        rx.a(gm5Var, rxVar.n);
        rx.a(gm5Var, rxVar.t);
        rx.a(gm5Var, rxVar.s);
        rx.a(gm5Var, rxVar.q);
        rx.a(gm5Var, rxVar.r);
        rx.a(gm5Var, rxVar.u);
        rx.a(gm5Var, rxVar.w);
        rx.a(gm5Var, rxVar.x);
        rx.a(gm5Var, rxVar.b);
        rx.a(gm5Var, rxVar.c);
        rx.a(gm5Var, rxVar.o);
        rx.a(gm5Var, rxVar.p);
        rx.a(gm5Var, rxVar.v);
        rx.a(gm5Var, rxVar.y);
        rx.a(gm5Var, rxVar.z);
        rx.a(gm5Var, rxVar.A);
    }

    public static SpannableStringBuilder f(int i, CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) rf6.M0(i, null));
        return spannableStringBuilder;
    }

    public static CharSequence g(gm5 gm5Var, iy iyVar, gx gxVar) {
        StaticLayout staticLayout;
        if (gxVar != null && (staticLayout = gxVar.d) != null) {
            SpannableStringBuilder spannableStringBuilder = gxVar.H;
            if (spannableStringBuilder != null) {
                return spannableStringBuilder;
            }
            CharSequence text = staticLayout.getText();
            if (!(text instanceof Spannable)) {
                return text;
            }
            Spannable spannable = (Spannable) text;
            ose[] oseVarArr = (ose[]) spannable.getSpans(0, spannable.length(), ose.class);
            SpannableStringBuilder spannableStringBuilder2 = text;
            if (oseVarArr != null) {
                spannableStringBuilder2 = text;
                if (oseVarArr.length != 0) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannable);
                    for (ose oseVar : oseVarArr) {
                        int spanStart = spannableStringBuilder3.getSpanStart(oseVar);
                        int spanEnd = spannableStringBuilder3.getSpanEnd(oseVar);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            spannableStringBuilder3.setSpan(new cm(gm5Var, iyVar, oseVar, (byte) 1), spanStart, spanEnd, 33);
                        }
                    }
                    gxVar.H = spannableStringBuilder3;
                    spannableStringBuilder2 = spannableStringBuilder3;
                }
            }
            return spannableStringBuilder2;
        }
        return null;
    }

    public static wjc h0(wjc wjcVar, xx xxVar) {
        if (wjcVar instanceof zx) {
            zx zxVar = (zx) wjcVar;
            zx zxVar2 = new zx();
            zxVar2.a = zxVar.a;
            zxVar2.b = zxVar.b;
            zxVar2.c = zxVar.c;
            zxVar2.d = h0(zxVar.d, xxVar);
            return zxVar2;
        } else if (wjcVar instanceof cy) {
            cy cyVar = (cy) wjcVar;
            cy cyVar2 = new cy();
            cyVar2.a = cyVar.a;
            cyVar2.b = cyVar.b;
            cyVar2.c = cyVar.c;
            cyVar2.d = h0(cyVar.d, xxVar);
            return cyVar2;
        } else {
            return xxVar;
        }
    }

    public static boolean i(defpackage.gm5 r25, defpackage.iy r26, android.view.MotionEvent r27, android.view.View r28, defpackage.gx r29, int r30, int r31) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.i(gm5, iy, android.view.MotionEvent, android.view.View, gx, int, int):boolean");
    }

    public static gx m(gm5 gm5Var, View view, CharSequence charSequence, urc urcVar, int i, int i2, wjc wjcVar, iy iyVar) {
        return n(gm5Var, view, charSequence, urcVar, i, i2, wjcVar, Layout.Alignment.ALIGN_NORMAL, 0, iyVar);
    }

    public static defpackage.gx n(defpackage.gm5 r19, android.view.View r20, java.lang.CharSequence r21, defpackage.urc r22, int r23, int r24, defpackage.wjc r25, android.text.Layout.Alignment r26, int r27, defpackage.iy r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.n(gm5, android.view.View, java.lang.CharSequence, urc, int, int, wjc, android.text.Layout$Alignment, int, iy):gx");
    }

    public static void o(gm5 gm5Var, boolean z) {
        int i;
        if (v1 == null) {
            v1 = new Paint();
            u1 = new Paint();
            Paint paint = new Paint(1);
            x1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            x1.setStrokeWidth(pm.M(1.0f));
            Paint paint2 = new Paint();
            y1 = paint2;
            paint2.setStyle(style);
            y1.setStrokeWidth(pm.M(1.0f) / 2.0f);
            z1 = new Paint();
            A1 = new Paint();
            B1 = new Paint();
            C1 = new Paint(1);
            D1 = new Paint(1);
            t1 = new Paint();
            w1 = new Paint();
            E1 = new Paint(1);
        } else if (!z) {
            return;
        }
        int v0 = ave.v0(null, ave.X5, false);
        float green = Color.green(v0) * 0.7152f;
        float A = c50.A(Color.blue(v0), 0.0722f, green + (Color.red(v0) * 0.2126f), 255.0f);
        Paint paint3 = D1;
        if (A <= 0.705f) {
            i = -3041234;
        } else {
            i = -6551;
        }
        paint3.setColor(i);
        Paint paint4 = C1;
        int i2 = ave.E6;
        paint4.setColor(ave.v0(null, i2, false) & 872415231);
        C1.setPathEffect(q96.c());
        B1.setColor(ave.v0(null, i2, false) & 872415231);
        B1.setPathEffect(q96.c());
        Paint paint5 = y1;
        int i3 = ave.e6;
        paint5.setColor(ave.v0(null, i3, false));
        x1.setColor(ave.v0(null, i3, false));
        t1.setColor(251658240);
        w1.setColor(ave.v0(null, ave.X6, false));
        E1.setColor(ave.v0(null, i2, false) & 872415231);
        E1.setPathEffect(q96.c());
        int v02 = ave.v0(null, ave.G6, false);
        int red = Color.red(v02);
        int green2 = Color.green(v02);
        int blue = Color.blue(v02);
        A1.setColor(Color.argb(20, red, green2, blue));
        z1.setColor(Color.argb(34, red, green2, blue));
        int v03 = ave.v0(null, i2, false);
        u1.setColor(Color.argb(20, Color.red(v03), Color.green(v03), Color.blue(v03)));
        v1.setColor(ave.v0(null, ave.Fd, false));
    }

    public static void r(Canvas canvas, gm5 gm5Var, wjc wjcVar, int i) {
        int i2;
        int M;
        int M2;
        if (wjcVar != null && gm5Var != null && v1 != null) {
            int i3 = 0;
            if (wjcVar.bottom) {
                i2 = pm.M(6.0f);
            } else {
                i2 = 0;
            }
            int i4 = i - i2;
            int i5 = wjcVar.quoteLevels;
            if (i5 == 0) {
                if (wjcVar.level > 0) {
                    canvas.drawRect(pm.M(18.0f), 0.0f, pm.M(2.0f) + M2, i4, v1);
                    return;
                }
                return;
            }
            while (i5 != 0) {
                if ((i5 & 1) != 0) {
                    canvas.drawRect(pm.M((i3 * 14) + 18), 0.0f, pm.M(2.0f) + M, i4, v1);
                }
                i5 >>>= 1;
                i3++;
            }
        }
    }

    public static void s(defpackage.gm5 r2, android.graphics.Canvas r3, defpackage.zse r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.s(gm5, android.graphics.Canvas, zse, int):void");
    }

    public static urc t(int i, wjc wjcVar) {
        if (i == 2) {
            urc t = t(0, wjcVar);
            if (t instanceof isc) {
                t = null;
            }
            urc t2 = t(1, wjcVar);
            if (t2 instanceof isc) {
                t2 = null;
            }
            if (t != null) {
                if (t2 == null) {
                    return t;
                }
                ?? urcVar = new urc();
                urcVar.text_plain = " ";
                urc urcVar2 = new urc();
                urcVar2.texts.add(t);
                urcVar2.texts.add(urcVar);
                urcVar2.texts.add(t2);
                return urcVar2;
            } else if (t2 != null) {
                return t2;
            }
        } else if (wjcVar instanceof qkc) {
            qkc qkcVar = (qkc) wjcVar;
            if (i == 0) {
                return qkcVar.caption.text;
            }
            if (i == 1) {
                return qkcVar.caption.credit;
            }
        } else if (wjcVar instanceof olc) {
            olc olcVar = (olc) wjcVar;
            if (i == 0) {
                return olcVar.caption.text;
            }
            if (i == 1) {
                return olcVar.caption.credit;
            }
        } else if (wjcVar instanceof jlc) {
            jlc jlcVar = (jlc) wjcVar;
            if (i == 0) {
                return jlcVar.caption.text;
            }
            if (i == 1) {
                return jlcVar.caption.credit;
            }
        } else if (wjcVar instanceof jkc) {
            jkc jkcVar = (jkc) wjcVar;
            if (i == 0) {
                return jkcVar.caption.text;
            }
            if (i == 1) {
                return jkcVar.caption.credit;
            }
        } else if (wjcVar instanceof pkc) {
            pkc pkcVar = (pkc) wjcVar;
            if (i == 0) {
                return pkcVar.caption.text;
            }
            if (i == 1) {
                return pkcVar.caption.credit;
            }
        } else if (wjcVar instanceof dkc) {
            return ((dkc) wjcVar).caption_text;
        } else {
            if (wjcVar instanceof wlc) {
                wlc wlcVar = (wlc) wjcVar;
                if (i == 0) {
                    return wlcVar.caption.text;
                }
                if (i == 1) {
                    return wlcVar.caption.credit;
                }
            } else if (wjcVar instanceof mlc) {
                return ((mlc) wjcVar).caption_text;
            } else {
                if (wjcVar instanceof zjc) {
                    zjc zjcVar = (zjc) wjcVar;
                    if (i == 0) {
                        return zjcVar.caption.text;
                    }
                    if (i == 1) {
                        return zjcVar.caption.credit;
                    }
                } else if (wjcVar instanceof lkc) {
                    return t(i, ((lkc) wjcVar).cover);
                } else {
                    if (wjcVar instanceof elc) {
                        elc elcVar = (elc) wjcVar;
                        if (i == 0) {
                            return elcVar.caption.text;
                        }
                        if (i == 1) {
                            return elcVar.caption.credit;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static l u() {
        l lVar;
        l lVar2 = h1;
        if (lVar2 == null) {
            synchronized (l.class) {
                lVar = h1;
                if (lVar == null) {
                    lVar = new l();
                    h1 = lVar;
                }
            }
            return lVar;
        }
        return lVar2;
    }

    public static View v(View view) {
        bb9 bb9Var;
        if (view instanceof fw) {
            bb9 bb9Var2 = ((fw) view).d;
            if (bb9Var2 != null) {
                return v(bb9Var2.a);
            }
            return view;
        } else if ((view instanceof iw) && (bb9Var = ((iw) view).d) != null) {
            return v(bb9Var.a);
        } else {
            return view;
        }
    }

    public static wjc w(wjc wjcVar) {
        if (wjcVar instanceof zx) {
            wjc wjcVar2 = ((zx) wjcVar).d;
            if (wjcVar2 != null) {
                return w(wjcVar2);
            }
            return wjcVar2;
        } else if (wjcVar instanceof cy) {
            wjc wjcVar3 = ((cy) wjcVar).d;
            if (wjcVar3 != null) {
                return w(wjcVar3);
            }
            return wjcVar3;
        } else {
            return wjcVar;
        }
    }

    public static urc x(urc urcVar) {
        if (urcVar == null) {
            return null;
        }
        if (urcVar instanceof jsc) {
            return x(((jsc) urcVar).text);
        }
        if (urcVar instanceof msc) {
            return x(((msc) urcVar).text);
        }
        if (urcVar instanceof asc) {
            return x(((asc) urcVar).text);
        }
        if (urcVar instanceof ysc) {
            return x(((ysc) urcVar).text);
        }
        if (urcVar instanceof usc) {
            return x(((usc) urcVar).text);
        }
        if (urcVar instanceof hsc) {
            return x(((hsc) urcVar).text);
        }
        if (urcVar instanceof zsc) {
            return x(((zsc) urcVar).text);
        }
        if (urcVar instanceof vrc) {
            x(((vrc) urcVar).text);
            return urcVar;
        } else if (urcVar instanceof vsc) {
            return x(((vsc) urcVar).text);
        } else {
            if (urcVar instanceof wsc) {
                return x(((wsc) urcVar).text);
            }
            if (urcVar instanceof nsc) {
                return x(((nsc) urcVar).text);
            }
            if (urcVar instanceof rsc) {
                return x(((rsc) urcVar).text);
            }
            if (urcVar instanceof tsc) {
                return x(((tsc) urcVar).text);
            }
            return urcVar;
        }
    }

    public static CharSequence y(urc urcVar) {
        if (urcVar == null) {
            return "";
        }
        if (urcVar instanceof jsc) {
            return y(((jsc) urcVar).text);
        }
        if (urcVar instanceof msc) {
            return y(((msc) urcVar).text);
        }
        if (urcVar instanceof asc) {
            return y(((asc) urcVar).text);
        }
        if (urcVar instanceof ysc) {
            return y(((ysc) urcVar).text);
        }
        if (urcVar instanceof usc) {
            return y(((usc) urcVar).text);
        }
        if (urcVar instanceof hsc) {
            return y(((hsc) urcVar).text);
        }
        if (urcVar instanceof zsc) {
            return y(((zsc) urcVar).text);
        }
        if (urcVar instanceof ssc) {
            return ((ssc) urcVar).text_plain;
        }
        if (urcVar instanceof vrc) {
            return y(((vrc) urcVar).text);
        }
        if (urcVar instanceof isc) {
            return "";
        }
        if (urcVar instanceof dsc) {
            StringBuilder sb = new StringBuilder();
            int size = urcVar.texts.size();
            for (int i = 0; i < size; i++) {
                sb.append(y(urcVar.texts.get(i)));
            }
            return sb;
        } else if (urcVar instanceof vsc) {
            return y(((vsc) urcVar).text);
        } else {
            if (urcVar instanceof wsc) {
                return y(((wsc) urcVar).text);
            }
            if (urcVar instanceof nsc) {
                return y(((nsc) urcVar).text);
            }
            if (!(urcVar instanceof rsc)) {
                return "";
            }
            return y(((rsc) urcVar).text);
        }
    }

    public static CharSequence z(gm5 gm5Var, tcd tcdVar, View view, urc urcVar, urc urcVar2, wjc wjcVar, int i) {
        ose oseVar;
        ose oseVar2;
        TextPaint textPaint = null;
        if (urcVar2 == null) {
            return null;
        }
        if (urcVar2 instanceof jsc) {
            return z(gm5Var, tcdVar, view, urcVar, ((jsc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof msc) {
            return z(gm5Var, tcdVar, view, urcVar, ((msc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof asc) {
            return z(gm5Var, tcdVar, view, urcVar, ((asc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof ysc) {
            return z(gm5Var, tcdVar, view, urcVar, ((ysc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof usc) {
            return z(gm5Var, tcdVar, view, urcVar, ((usc) urcVar2).text, wjcVar, i);
        }
        if (urcVar2 instanceof hsc) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, ((hsc) urcVar2).text, wjcVar, i));
            MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
            if (spannableStringBuilder.length() != 0) {
                if (metricAffectingSpanArr == null || metricAffectingSpanArr.length == 0) {
                    textPaint = B(gm5Var, urcVar, urcVar2, wjcVar);
                }
                spannableStringBuilder.setSpan(new ose(textPaint, "mailto:" + C(urcVar2)), 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = 0;
        if (urcVar2 instanceof zsc) {
            zsc zscVar = (zsc) urcVar2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, zscVar.text, wjcVar, i));
            MetricAffectingSpan[] metricAffectingSpanArr2 = (MetricAffectingSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), MetricAffectingSpan.class);
            if (metricAffectingSpanArr2 == null || metricAffectingSpanArr2.length == 0) {
                textPaint = B(gm5Var, urcVar, urcVar2, wjcVar);
            }
            if (zscVar.webpage_id != 0) {
                oseVar2 = new ose(textPaint, C(urcVar2));
            } else {
                oseVar2 = new ose(textPaint, C(urcVar2));
            }
            if (spannableStringBuilder2.length() != 0) {
                spannableStringBuilder2.setSpan(oseVar2, 0, spannableStringBuilder2.length(), 33);
            }
            return spannableStringBuilder2;
        } else if (urcVar2 instanceof ssc) {
            return ((ssc) urcVar2).text_plain;
        } else {
            if (urcVar2 instanceof vrc) {
                vrc vrcVar = (vrc) urcVar2;
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, vrcVar.text, wjcVar, i));
                String str = vrcVar.name;
                ?? metricAffectingSpan = new MetricAffectingSpan();
                metricAffectingSpan.a = str.toLowerCase();
                spannableStringBuilder3.setSpan(metricAffectingSpan, 0, spannableStringBuilder3.length(), 17);
                return spannableStringBuilder3;
            }
            if (!(urcVar2 instanceof isc)) {
                char c = '\n';
                int i2 = 1;
                if (urcVar2 instanceof dsc) {
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    int size = urcVar2.texts.size();
                    int i3 = 0;
                    while (i3 < size) {
                        urc urcVar3 = urcVar2.texts.get(i3);
                        urc x = x(urcVar3);
                        int i4 = (i < 0 || !(urcVar3 instanceof zsc) || ((zsc) urcVar3).webpage_id == j) ? 0 : i2;
                        if (i4 != 0 && spannableStringBuilder4.length() != 0 && spannableStringBuilder4.charAt(spannableStringBuilder4.length() - i2) != c) {
                            spannableStringBuilder4.append((CharSequence) " ");
                            spannableStringBuilder4.setSpan(new Object(), spannableStringBuilder4.length() - i2, spannableStringBuilder4.length(), 33);
                        }
                        int i5 = i3;
                        int i6 = i2;
                        CharSequence z = z(gm5Var, tcdVar, view, urcVar, urcVar3, wjcVar, i);
                        int A = A(x);
                        int length = spannableStringBuilder4.length();
                        spannableStringBuilder4.append(z);
                        if (A != 0 && !(z instanceof SpannableStringBuilder)) {
                            if ((A & 8) == 0 && (A & 512) == 0) {
                                if (length != spannableStringBuilder4.length()) {
                                    TextPaint B = B(gm5Var, urcVar, x, wjcVar);
                                    ?? metricAffectingSpan2 = new MetricAffectingSpan();
                                    metricAffectingSpan2.a = B;
                                    spannableStringBuilder4.setSpan(metricAffectingSpan2, length, spannableStringBuilder4.length(), 33);
                                }
                            } else {
                                String C = C(urcVar3);
                                if (C == null) {
                                    C = C(urcVar);
                                }
                                if ((A & 512) != 0) {
                                    oseVar = new ose(B(gm5Var, urcVar, x, wjcVar), C);
                                } else {
                                    oseVar = new ose(B(gm5Var, urcVar, x, wjcVar), C);
                                }
                                if (length != spannableStringBuilder4.length()) {
                                    spannableStringBuilder4.setSpan(oseVar, length, spannableStringBuilder4.length(), 33);
                                }
                            }
                        }
                        if (i4 != 0 && i5 != size - 1) {
                            spannableStringBuilder4.append((CharSequence) " ");
                            spannableStringBuilder4.setSpan(new Object(), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                        }
                        i3 = i5 + 1;
                        i2 = i6;
                        c = '\n';
                        j = 0;
                    }
                    return spannableStringBuilder4;
                } else if (urcVar2 instanceof vsc) {
                    return z(gm5Var, tcdVar, view, urcVar, ((vsc) urcVar2).text, wjcVar, i);
                } else {
                    if (urcVar2 instanceof wsc) {
                        return z(gm5Var, tcdVar, view, urcVar, ((wsc) urcVar2).text, wjcVar, i);
                    }
                    if (urcVar2 instanceof nsc) {
                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, ((nsc) urcVar2).text, wjcVar, i));
                        MetricAffectingSpan[] metricAffectingSpanArr3 = (MetricAffectingSpan[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder5.length() != 0) {
                            if (metricAffectingSpanArr3 == null || metricAffectingSpanArr3.length == 0) {
                                textPaint = B(gm5Var, urcVar, urcVar2, wjcVar);
                            }
                            ?? metricAffectingSpan3 = new MetricAffectingSpan();
                            metricAffectingSpan3.a = textPaint;
                            spannableStringBuilder5.setSpan(metricAffectingSpan3, 0, spannableStringBuilder5.length(), 33);
                        }
                        return spannableStringBuilder5;
                    } else if (urcVar2 instanceof tsc) {
                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, ((tsc) urcVar2).text, wjcVar, i));
                        if (spannableStringBuilder6.length() != 0) {
                            ?? obj = new Object();
                            obj.a |= 256;
                            spannableStringBuilder6.setSpan(new rte(obj, 0), 0, spannableStringBuilder6.length(), 33);
                        }
                        return spannableStringBuilder6;
                    } else if (urcVar2 instanceof rsc) {
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(z(gm5Var, tcdVar, view, urcVar, ((rsc) urcVar2).text, wjcVar, i));
                        MetricAffectingSpan[] metricAffectingSpanArr4 = (MetricAffectingSpan[]) spannableStringBuilder7.getSpans(0, spannableStringBuilder7.length(), MetricAffectingSpan.class);
                        if (spannableStringBuilder7.length() != 0) {
                            if (metricAffectingSpanArr4 == null || metricAffectingSpanArr4.length == 0) {
                                textPaint = B(gm5Var, urcVar, urcVar2, wjcVar);
                            }
                            spannableStringBuilder7.setSpan(new ose(textPaint, "tel:" + C(urcVar2)), 0, spannableStringBuilder7.length(), 33);
                        }
                        return spannableStringBuilder7;
                    } else if (urcVar2 instanceof lsc) {
                        lsc lscVar = (lsc) urcVar2;
                        TLRPC.Document b = hy.b(tcdVar, lscVar.document_id);
                        TLRPC.Photo f = hy.f(tcdVar, lscVar.photo_id);
                        if (b != null) {
                            SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder("*");
                            int M = pm.M(lscVar.w);
                            int M2 = pm.M(lscVar.h);
                            int abs = Math.abs(i);
                            if (M > abs) {
                                M2 = (int) (M2 * (abs / M));
                                M = abs;
                            }
                            if (view != null) {
                                int i7 = ave.X5;
                                ((l) gm5Var).getClass();
                                boolean z2 = pm.B(ave.v0(null, i7, false)) <= 0.705f;
                                ?? replacementSpan = new ReplacementSpan();
                                Locale locale = Locale.US;
                                String str2 = M + "_" + M2 + "_i";
                                replacementSpan.b = M;
                                replacementSpan.c = M2;
                                boolean z3 = z2;
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                replacementSpan.a = imageReceiver;
                                imageReceiver.N0 = true;
                                if (z3) {
                                    imageReceiver.k1 = new une((byte) 22);
                                }
                                imageReceiver.X(tq5.c(b), str2, tq5.d(le4.y(b.thumbs, 90, false, null, false), b), str2, null, -1L, null, tcdVar, 1);
                                spannableStringBuilder8.setSpan(replacementSpan, 0, spannableStringBuilder8.length(), 33);
                            }
                            return spannableStringBuilder8;
                        } else if (f instanceof w6g) {
                            w6g w6gVar = (w6g) f;
                            SpannableStringBuilder spannableStringBuilder9 = new SpannableStringBuilder("*");
                            int M3 = pm.M(lscVar.w);
                            int M4 = pm.M(lscVar.h);
                            int abs2 = Math.abs(i);
                            if (M3 > abs2) {
                                M4 = (int) (M4 * (abs2 / M3));
                                M3 = abs2;
                            }
                            if (view != null) {
                                ?? replacementSpan2 = new ReplacementSpan();
                                replacementSpan2.b = M3;
                                replacementSpan2.c = M4;
                                ImageReceiver imageReceiver2 = new ImageReceiver(view);
                                replacementSpan2.a = imageReceiver2;
                                imageReceiver2.N0 = true;
                                x6g.g(w6gVar, imageReceiver2, new ud((byte) 10));
                                spannableStringBuilder9.setSpan(replacementSpan2, 0, spannableStringBuilder9.length(), 33);
                            }
                            return spannableStringBuilder9;
                        }
                    } else if (urcVar2 instanceof osc) {
                        osc oscVar = (osc) urcVar2;
                        if (oscVar.bitmap == null && !oscVar.tried) {
                            oscVar.tried = true;
                            g36 a = g36.a(oscVar.source, pm.M(20.0f), true);
                            if (a != null) {
                                oscVar.w = a.b;
                                oscVar.h = a.c;
                                oscVar.depth = a.d;
                                oscVar.bitmap = a.a;
                            }
                        }
                        if (oscVar.bitmap == null) {
                            String str3 = oscVar.source;
                            if (str3 != null) {
                                return str3;
                            }
                        } else {
                            SpannableStringBuilder spannableStringBuilder10 = new SpannableStringBuilder("￼");
                            Bitmap bitmap = oscVar.bitmap;
                            int i8 = oscVar.w;
                            int i9 = oscVar.h;
                            int i10 = ave.A6;
                            ((l) gm5Var).getClass();
                            spannableStringBuilder10.setSpan(new lse(view, bitmap, i8, i9, ave.v0(null, i10, false), oscVar.depth), 0, spannableStringBuilder10.length(), 33);
                            String str4 = oscVar.source;
                            if (str4 != null && !str4.isEmpty()) {
                                spannableStringBuilder10.setSpan(new fte(oscVar.source), 0, spannableStringBuilder10.length(), 33);
                            }
                            return spannableStringBuilder10;
                        }
                    } else {
                        return "not supported " + urcVar2;
                    }
                }
            }
            return "";
        }
    }

    public final void D() {
        int color;
        int v0;
        int v02;
        boolean z;
        float x;
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        wx wxVar = this.O;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.k0;
            if (wxVar != null) {
                x = wxVar.M * wxVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (wxVar != null) {
                animatorSet.playTogether(wxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(t43.h);
            animatorSet.addListener(new d(this, (byte) 0));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        articleViewer$WindowView.e = true;
        articleViewer$WindowView.h = this.N0;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        k kVar = this.y0[0];
        if (wxVar == null) {
            color = 0;
        } else {
            color = this.p0.getColor();
        }
        kVar.setBackgroundColor(color);
        c0(-1, arrayList.get(arrayList.size() - 2), true);
        k kVar2 = this.y0[0];
        kVar2.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        kVar2.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, kVar2.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(t43.h);
        animatorSet2.addListener(new d(this, (byte) 1));
        animatorSet2.start();
        gv gvVar = this.l0;
        k kVar3 = this.y0[0];
        if (kVar3 != null && oia.q0) {
            v0 = kVar3.getBackgroundColor();
        } else {
            v0 = ave.v0(null, ave.yl, false);
        }
        gvVar.setMenuColors(v0);
        gv gvVar2 = this.l0;
        k kVar4 = this.y0[0];
        if (kVar4 != null && oia.q0) {
            v02 = kVar4.getActionBarColor();
        } else {
            v02 = ave.v0(null, ave.yl, false);
        }
        gvVar2.d(v02, true);
        gv gvVar3 = this.l0;
        k kVar5 = this.y0[0];
        if (kVar5 != null && kVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        gvVar3.setIsTonsite(z);
        gv gvVar4 = this.l0;
        k kVar6 = this.y0[0];
        if (kVar6 != null && kVar6.c()) {
            z2 = true;
        }
        gvVar4.setIsLocal(z2);
        this.Y0 = true;
    }

    public final void E(int i) {
        int color;
        int v0;
        int v02;
        boolean z;
        float x;
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        ArticleViewer$WindowView articleViewer$WindowView = this.j0;
        wx wxVar = this.O;
        boolean z2 = false;
        if (size <= 1) {
            articleViewer$WindowView.e = false;
            articleViewer$WindowView.d = false;
            a aVar = this.k0;
            if (wxVar != null) {
                x = wxVar.M * wxVar.c.getWidth();
            } else {
                x = aVar.getX();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            float measuredWidth = aVar.getMeasuredWidth() - x;
            if (wxVar != null) {
                animatorSet.playTogether(wxVar.l(1.0f));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.k0, View.TRANSLATION_X, aVar.getMeasuredWidth()), ObjectAnimator.ofFloat(this.j0, i1, aVar.getMeasuredWidth()));
            }
            animatorSet.setDuration(Math.max((int) ((420.0f / aVar.getMeasuredWidth()) * measuredWidth), 250));
            animatorSet.setInterpolator(t43.h);
            animatorSet.addListener(new d(this, (byte) 2));
            animatorSet.start();
            this.Y0 = true;
            return;
        }
        articleViewer$WindowView.f = true;
        this.y0[1].setVisibility(0);
        this.y0[1].setAlpha(1.0f);
        this.y0[1].setTranslationX(0.0f);
        k kVar = this.y0[0];
        if (wxVar == null) {
            color = 0;
        } else {
            color = this.p0.getColor();
        }
        kVar.setBackgroundColor(color);
        c0(-1, arrayList.get(i), true);
        k kVar2 = this.y0[0];
        kVar2.getX();
        AnimatorSet animatorSet2 = new AnimatorSet();
        kVar2.getMeasuredWidth();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, kVar2.getMeasuredWidth()));
        animatorSet2.setDuration(420L);
        animatorSet2.setInterpolator(t43.h);
        animatorSet2.addListener(new e(this, i));
        animatorSet2.start();
        gv gvVar = this.l0;
        k kVar3 = this.y0[0];
        if (kVar3 != null && oia.q0) {
            v0 = kVar3.getBackgroundColor();
        } else {
            v0 = ave.v0(null, ave.yl, false);
        }
        gvVar.setMenuColors(v0);
        gv gvVar2 = this.l0;
        k kVar4 = this.y0[0];
        if (kVar4 != null && oia.q0) {
            v02 = kVar4.getActionBarColor();
        } else {
            v02 = ave.v0(null, ave.yl, false);
        }
        gvVar2.d(v02, true);
        gv gvVar3 = this.l0;
        k kVar5 = this.y0[0];
        if (kVar5 != null && kVar5.d()) {
            z = true;
        } else {
            z = false;
        }
        gvVar3.setIsTonsite(z);
        gv gvVar4 = this.l0;
        k kVar6 = this.y0[0];
        if (kVar6 != null && kVar6.c()) {
            z2 = true;
        }
        gvVar4.setIsLocal(z2);
        this.Y0 = true;
    }

    public final boolean G() {
        ArrayList arrayList = this.h0;
        if (arrayList.size() <= 0 || !(arrayList.get(0) instanceof tcd)) {
            return false;
        }
        return true;
    }

    public final void K() {
        this.Z = false;
        int i = 0;
        while (true) {
            k[] kVarArr = this.y0;
            if (i < kVarArr.length) {
                kVarArr[i].a();
                i++;
            } else {
                try {
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        this.P.getWindow().clearFlags(128);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.R;
            if (i2 < arrayList.size()) {
                ((h) arrayList.get(i2)).a(false);
                i2++;
            } else {
                this.k0.post(new ku(this, (byte) 11));
                ws7.f(this.b0).k(ws7.f1, new Object[0]);
                return;
            }
        }
    }

    public final boolean L(z77 z77Var, edd eddVar, String str, String str2) {
        edd eddVar2;
        boolean z;
        int lastIndexOf;
        String substring;
        boolean z2;
        ?? r5;
        String str3;
        int i;
        String lowerCase;
        vjc vjcVar;
        if (this.P == null) {
            return false;
        }
        wx wxVar = this.O;
        if (wxVar == null && this.Z) {
            return false;
        }
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && (eVar.getParentLayout() instanceof ActionBarLayout)) {
            pm.x1((ActionBarLayout) this.Q.getParentLayout());
        }
        if (z77Var != null) {
            if (eddVar == null) {
                eddVar2 = z77Var.k.media.webpage;
            } else {
                eddVar2 = eddVar;
            }
            if (eddVar2 != null && (vjcVar = eddVar2.cached_page) != null && vjcVar.local != null) {
                z = true;
            } else {
                z = false;
            }
            for (int i2 = 0; i2 < z77Var.k.entities.size(); i2++) {
                fec fecVar = z77Var.k.entities.get(i2);
                if (fecVar instanceof ffc) {
                    try {
                        String str4 = z77Var.k.message;
                        int i3 = fecVar.offset;
                        String lowerCase2 = str4.substring(i3, fecVar.length + i3).toLowerCase();
                        if (!TextUtils.isEmpty(eddVar2.cached_page.url)) {
                            lowerCase = eddVar2.cached_page.url.toLowerCase();
                        } else {
                            lowerCase = eddVar2.url.toLowerCase();
                        }
                        if (lowerCase2.contains(lowerCase) || lowerCase.contains(lowerCase2)) {
                            int lastIndexOf2 = lowerCase2.lastIndexOf(35);
                            if (lastIndexOf2 == -1) {
                                break;
                            }
                            substring = lowerCase2.substring(lastIndexOf2 + 1);
                            break;
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
            }
            substring = null;
        } else if (str != null && (lastIndexOf = str.lastIndexOf(35)) != -1) {
            substring = str.substring(lastIndexOf + 1);
            eddVar2 = eddVar;
            z = false;
        } else {
            eddVar2 = eddVar;
            z = false;
            substring = null;
        }
        ArrayList arrayList = this.h0;
        if (wxVar != null && !arrayList.isEmpty()) {
            z2 = z;
            r5 = 1;
        } else {
            z2 = z;
            r5 = 0;
        }
        if (r5 == 0) {
            arrayList.clear();
            this.k0.setTranslationX(0.0f);
            if (wxVar != null) {
                wxVar.M = 0.0f;
                wxVar.c.invalidate();
                wxVar.u();
                wxVar.r();
            }
            this.k0.setTranslationY(0.0f);
            this.y0[0].setTranslationY(0.0f);
            this.y0[0].setTranslationX(0.0f);
            this.y0[1].setTranslationX(0.0f);
            this.y0[0].setAlpha(1.0f);
            this.j0.setInnerTranslationX(0.0f);
            this.y0[0].f();
            V(pm.M(56.0f));
        }
        if (wxVar != null && ww0.U0) {
            wxVar.a.d();
        }
        if (eddVar2 != null) {
            boolean e2 = e(eddVar2, substring, r5);
            if (!z2) {
                if (!e2 && substring != null) {
                    str3 = substring;
                } else {
                    str3 = null;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.url = eddVar2.url;
                vjc vjcVar2 = eddVar2.cached_page;
                if (!(vjcVar2 instanceof TL_iv.TL_pagePart_layer82) && !vjcVar2.part) {
                    tLMethod.hash = eddVar2.hash;
                } else {
                    tLMethod.hash = 0;
                }
                if (z77Var != null) {
                    i = z77Var.K1;
                } else {
                    i = zhf.w0;
                }
                int i4 = i;
                ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new yu((l) this, i4, eddVar2, z77Var, (boolean) r5, str3));
            }
        } else {
            d(r5, str2);
        }
        gv gvVar = this.l0;
        if (gvVar != null && r5 == 0) {
            gvVar.setIsLocal(this.y0[0].c());
        }
        this.X = null;
        if (wxVar != null) {
            if (r5 == 0) {
                pm.F2(this.j0);
                wxVar.d = this.j0;
                wxVar.A();
                wxVar.c.addView(this.j0, g2i.c(-1.0f, -1));
            }
        } else if (!this.Z) {
            WindowManager windowManager = (WindowManager) this.P.getSystemService("window");
            if (this.a0) {
                try {
                    windowManager.removeView(this.j0);
                } catch (Exception unused) {
                }
            }
            try {
                WindowManager.LayoutParams layoutParams = this.i0;
                layoutParams.flags = -2013200384;
                if (Build.VERSION.SDK_INT >= 28) {
                    layoutParams.layoutInDisplayCutoutMode = 1;
                }
                this.j0.setFocusable(false);
                this.k0.setFocusable(false);
                windowManager.addView(this.j0, this.i0);
            } catch (Exception e3) {
                qe4.g(e3, true);
                return false;
            }
        } else {
            this.i0.flags &= -17;
            ((WindowManager) this.P.getSystemService("window")).updateViewLayout(this.j0, this.i0);
        }
        this.Z = true;
        this.d0 = (byte) 1;
        if (r5 == 0) {
            if (wxVar != null) {
                if (r5 != 0) {
                    wxVar.a.e();
                } else if (!wxVar.h) {
                    wxVar.q(wxVar.b);
                    wxVar.o();
                }
            } else {
                this.j0.setAlpha(0.0f);
                this.k0.setAlpha(0.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.k0, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.j0, View.TRANSLATION_X, pm.M(56.0f), 0.0f));
                this.e0 = new ku(this, (byte) 9);
                animatorSet.setDuration(150L);
                animatorSet.setInterpolator(this.g0);
                animatorSet.addListener(new kv(this, (byte) 0));
                this.f0 = System.currentTimeMillis();
                pm.h3(new cf2(this, animatorSet, (byte) 28));
            }
        }
        this.k0.setLayerType(2, null);
        return true;
    }

    public final void N(long j, s8d s8dVar) {
        if (s8dVar != null && (this.P instanceof LaunchActivity)) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", s8dVar.id);
            bundle.putString("botUser", "webpage" + j);
            ((LaunchActivity) this.P).v0(new wu1(bundle), false, true);
            l(false, true);
        }
    }

    public final void O(String str, String str2, fv fvVar) {
        Activity activity = this.P;
        if (activity != null && !activity.isFinishing()) {
            k kVar = this.y0[0];
            if (kVar != null && kVar.c()) {
                String M0 = rf6.M0(2131747314, null);
                int indexOf = M0.indexOf("%");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(String.format(M0, str));
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(new URLSpan(str), indexOf, str.length() + indexOf, 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, this.P);
                String M02 = rf6.M0(2131747311, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M02;
                bfVar.X = spannableStringBuilder;
                bfVar.l0 = false;
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131747349, null), new zu((Object) this, (Object) str, (Object) str2, (Object) fvVar, (byte) 0));
                alertDialog$Builder.o();
                return;
            }
            P(str, str2, fvVar);
        }
    }

    public final void P(String str, String str2, fv fvVar) {
        wx wxVar;
        fv fvVar2 = this.R0;
        if (fvVar2 != null) {
            fvVar2.a(false);
        }
        this.R0 = fvVar;
        if (this.K0 != 0) {
            ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, false);
            this.K0 = 0;
        }
        boolean[] zArr = new boolean[1];
        if (j4h.n(this.P, str, false)) {
            if (this.h0.isEmpty() && (wxVar = this.O) != null) {
                wxVar.a(false);
                return;
            }
            return;
        }
        av avVar = new av(this, str, zArr, fvVar);
        int i = this.M0 + 1;
        this.M0 = i;
        Z(true);
        ?? tLMethod = new TLMethod();
        tLMethod.url = str;
        tLMethod.hash = 0;
        this.K0 = ConnectionsManager.getInstance(this.b0).sendRequest(tLMethod, new bv(this, i, fvVar, str2, avVar, (oce) tLMethod));
        if (fvVar != null) {
            fvVar.b = new rg7(this, i, fvVar, (byte) 5);
            fvVar.d();
        }
    }

    public final void Q() {
        int v0;
        int v02;
        TextView textView = this.G0;
        if (textView != null) {
            int i = ave.c6;
            rq9 d0 = ave.d0(ave.v0(null, i, false), 2, -1);
            xve M = bwe.M(i);
            textView.setBackground(d0);
            bwe.j(textView, d0, null, M, null);
            bwe.X(this.G0, ave.y8, null);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.F0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            bwe.h(ave.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
        ImageView imageView = this.v0;
        if (imageView != null) {
            bwe.s(imageView, ave.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView2 = this.v0;
            int i2 = ave.t8;
            bwe.R(imageView2, ave.d0(ave.v0(null, i2, false), 1, -1), null, bwe.M(i2), null);
        }
        ImageView imageView3 = this.w0;
        if (imageView3 != null) {
            bwe.s(imageView3, ave.A6, null, PorterDuff.Mode.MULTIPLY);
            ImageView imageView4 = this.w0;
            int i3 = ave.t8;
            bwe.R(imageView4, ave.d0(ave.v0(null, i3, false), 1, -1), null, bwe.M(i3), null);
        }
        xo xoVar = this.x0;
        if (xoVar != null) {
            bwe.U(xoVar, ave.A6, null);
        }
        gv gvVar = this.l0;
        if (gvVar != null) {
            k kVar = this.y0[0];
            if (kVar != null && oia.q0) {
                v0 = kVar.getBackgroundColor();
            } else {
                v0 = ave.v0(null, ave.yl, false);
            }
            gvVar.setMenuColors(v0);
            gv gvVar2 = this.l0;
            k kVar2 = this.y0[0];
            if (kVar2 != null && oia.q0) {
                v02 = kVar2.getActionBarColor();
            } else {
                v02 = ave.v0(null, ave.yl, false);
            }
            gvVar2.d(v02, true);
        }
        this.p0.setColor(ave.v0(null, ave.yl, false));
    }

    public final void S() {
        int K0;
        int i;
        boolean z = false;
        k kVar = this.y0[0];
        if (kVar.c.I != null && (K0 = kVar.d.K0()) != -1) {
            View m = this.y0[0].d.m(K0);
            if (m != null) {
                i = m.getTop();
            } else {
                i = 0;
            }
            String str = "article" + this.y0[0].c.I.id;
            SharedPreferences.Editor putInt = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).edit().putInt(str, K0).putInt(str.concat("o"), i);
            String concat = str.concat("r");
            Point point = pm.q;
            if (point.x > point.y) {
                z = true;
            }
            putInt.putBoolean(concat, z).commit();
        }
    }

    public final boolean T(String str, boolean z) {
        String lowerCase;
        int i;
        Integer num = 0;
        if (!TextUtils.isEmpty(str)) {
            String lowerCase2 = str.toLowerCase();
            Integer num2 = (Integer) this.y0[0].c.h.get(lowerCase2);
            if (num2 != null) {
                vrc vrcVar = (vrc) this.y0[0].c.r.get(lowerCase2);
                if (vrcVar != null) {
                    ?? tLObject = new TLObject();
                    boolean isEmpty = TextUtils.isEmpty(this.y0[0].c.I.cached_page.url);
                    k[] kVarArr = this.y0;
                    if (!isEmpty) {
                        lowerCase = kVarArr[0].c.I.cached_page.url.toLowerCase();
                    } else {
                        lowerCase = kVarArr[0].c.I.url.toLowerCase();
                    }
                    tLObject.text = x6g.d(vrcVar.text, lowerCase, lowerCase2);
                    this.y0[0].c.getClass();
                    int I = iy.I(tLObject);
                    rc9 x = this.y0[0].c.x(null, I);
                    View view = x.a;
                    this.y0[0].c.H(I, x, tLObject, 0, 0, false);
                    sy0 j = qp8.j(this.P, false, 1, null);
                    j.w0 = false;
                    j.x0 = false;
                    LinearLayout linearLayout = new LinearLayout(this.P);
                    linearLayout.setOrientation(1);
                    ate ateVar = new ate();
                    this.U0 = ateVar;
                    ateVar.Q(linearLayout);
                    this.U0.D = new iv(this, (byte) 1);
                    ac acVar = new ac(this.P, (byte) 15);
                    acVar.setTextSize(1, 16.0f);
                    acVar.setTypeface(pm.o());
                    acVar.setText(rf6.M0(2131748834, null));
                    if (this.y0[0].c.K) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                    acVar.setGravity(i | 16);
                    acVar.setTextColor(ave.v0(null, ave.A6, false));
                    acVar.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                    linearLayout.addView(acVar, new LinearLayout.LayoutParams(-1, pm.M(48.0f) + 1));
                    view.setTag("bottomSheet");
                    linearLayout.addView(view, g2i.k(0.0f, 7.0f, 0.0f, 0.0f, -1, -2));
                    lte m = this.U0.m(this.P);
                    o2a o2aVar = new o2a(this, this.P, linearLayout, (byte) 1);
                    j.A0 = new dv(this, (byte) 0);
                    o2aVar.addView(linearLayout, -1, -2);
                    o2aVar.addView(m, -1, -2);
                    j.Q = o2aVar;
                    if (this.T0.w()) {
                        this.T0.e(false);
                    }
                    this.M = j;
                    Y(j);
                    return true;
                } else if (num2.intValue() >= 0 && num2.intValue() < this.y0[0].c.e.size()) {
                    wjc wjcVar = (wjc) this.y0[0].c.e.get(num2.intValue());
                    wjc w = w(wjcVar);
                    if ((w instanceof xx) && M((xx) w)) {
                        this.y0[0].c.M();
                        this.y0[0].c.f();
                    }
                    int indexOf = this.y0[0].c.d.indexOf(wjcVar);
                    if (indexOf != -1) {
                        num2 = Integer.valueOf(indexOf);
                    }
                    Integer num3 = (Integer) this.y0[0].c.n.get(lowerCase2);
                    if (num3 != null) {
                        if (num3.intValue() == -1) {
                            this.y0[0].c.getClass();
                            int I2 = iy.I(wjcVar);
                            rc9 x2 = this.y0[0].c.x(null, I2);
                            this.y0[0].c.H(I2, x2, wjcVar, 0, 0, false);
                            x2.a.measure(View.MeasureSpec.makeMeasureSpec(this.y0[0].b.getMeasuredWidth(), 1073741824), 0);
                            Integer num4 = (Integer) this.y0[0].c.n.get(lowerCase2);
                            if (num4.intValue() != -1) {
                                num = num4;
                            }
                        } else {
                            num = num3;
                        }
                    }
                    if (this.y0[0].c.M) {
                        num2 = Integer.valueOf(num2.intValue() + 1);
                    }
                    if (z) {
                        wqa wqaVar = new wqa(this.y0[0].getContext());
                        wqaVar.a = num2.intValue();
                        wqaVar.s = (-pm.M(56.0f)) - num.intValue();
                        this.y0[0].d.v0(wqaVar);
                        return true;
                    }
                    this.y0[0].d.g1(num2.intValue(), (-pm.M(56.0f)) - num.intValue());
                    return true;
                }
            }
        }
        return false;
    }

    public final void U(int r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.l.U(int):void");
    }

    public final void V(int i) {
        gv gvVar = this.l0;
        if (gvVar != null && !gvVar.a0 && !gvVar.d0) {
            int j = Utilities.j(i, pm.M(56.0f), pm.M(24.0f));
            this.N0 = j;
            this.l0.setHeight(j);
            this.T0.x = this.N0;
            int i2 = 0;
            while (true) {
                k[] kVarArr = this.y0;
                if (i2 < kVarArr.length) {
                    kVarArr[i2].b.setTopGlowOffset(this.N0);
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public final void W(Activity activity, org.telegram.ui.ActionBar.e eVar) {
        int i;
        boolean z;
        int v0;
        int i2;
        int i3;
        wx wxVar;
        s56 s56Var = this.Z0;
        if (s56Var != null) {
            s56Var.a();
            this.Z0 = null;
        }
        this.Z0 = LaunchActivity.d0();
        this.Q = eVar;
        if (!(eVar instanceof a44)) {
            i = eVar.getCurrentAccount();
        } else {
            i = zhf.w0;
        }
        this.b0 = i;
        ws7.f(i).b(this, ws7.g2);
        ws7.f(this.b0).b(this, ws7.h2);
        ws7.f(this.b0).b(this, ws7.i2);
        ws7.f(this.b0).b(this, ws7.j2);
        ws7.f(this.b0).b(this, ws7.r4);
        Activity activity2 = this.P;
        if (activity2 != activity && (activity2 == null || !this.N || (wxVar = this.O) == null || wxVar.e == null)) {
            this.P = activity;
            this.a = org.telegram.messenger.a.b.getSharedPreferences("articles", 0).getInt("font_type", 0);
            o(this, false);
            this.p0 = new Paint();
            this.q0 = activity.getResources().getDrawable(2131231629);
            this.r0 = new Paint();
            ArticleViewer$WindowView articleViewer$WindowView = new ArticleViewer$WindowView(this, activity);
            this.j0 = articleViewer$WindowView;
            articleViewer$WindowView.setWillNotDraw(false);
            this.j0.setClipChildren(true);
            this.j0.setFocusable(false);
            a aVar = new a(this, activity);
            this.k0 = aVar;
            this.j0.addView(aVar, g2i.e(-1, -1, 51));
            if (this.O == null) {
                this.j0.setFitsSystemWindows(true);
                this.k0.setOnApplyWindowInsetsListener(new gu((byte) 0));
            }
            FrameLayout frameLayout = new FrameLayout(activity);
            this.T = frameLayout;
            frameLayout.setBackgroundColor(-16777216);
            this.T.setVisibility(4);
            this.j0.addView(this.T, g2i.c(-1.0f, -1));
            ny nyVar = new ny(activity);
            this.V = nyVar;
            nyVar.setVisibility(0);
            this.V.setBackgroundColor(-16777216);
            this.T.addView(this.V, g2i.e(-1, -1, 17));
            this.U = new TextureView(activity);
            this.y0 = new k[2];
            int i4 = 0;
            while (true) {
                k[] kVarArr = this.y0;
                if (i4 >= kVarArr.length) {
                    break;
                }
                k kVar = new k(this, activity);
                kVarArr[i4] = kVar;
                if (i4 == 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                kVar.setVisibility(i3);
                this.k0.addView(kVar, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
                kVar.b.setOnItemLongClickListener(new ju(this));
                kVar.b.setOnItemClickListener(new defpackage.n(this, kVar, (byte) 14));
                i4++;
            }
            this.k0.addView(new FrameLayout(activity), g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
            this.A0.setColor(-16777216);
            this.B0.setColor(-16777216);
            this.E0.setColor(-14408666);
            this.C0.setColor(-16777216);
            gv gvVar = new gv(this, activity);
            this.l0 = gvVar;
            if (this.O != null) {
                z = true;
            } else {
                z = false;
            }
            gvVar.i0 = z;
            this.k0.addView(gvVar, g2i.e(-1, -2, 48));
            this.l0.setOnClickListener(new defpackage.s(this, activity, (byte) 17));
            this.l0.f0.addTextChangedListener(new defpackage.u(this, (byte) 4));
            ib ibVar = new ib(activity);
            this.m0 = ibVar;
            ibVar.setOpenProgress(0.0f);
            this.m0.x.l(new defpackage.x(this, (byte) 4));
            this.k0.addView(this.m0, g2i.c(-1.0f, -1));
            this.n0 = new ku(this, (byte) 0);
            this.l0.P.setOnClickListener(new iu(this, (byte) 2));
            this.l0.P.setOnLongClickListener(new lu(this, (byte) 0));
            this.l0.setMenuListener(new x0(this, activity, (byte) 3));
            this.l0.S.setOnClickListener(new iu(this, (byte) 3));
            c6 c6Var = new c6(this.P, (byte) 1);
            this.u0 = c6Var;
            c6Var.setOnTouchListener(new s8((byte) 14));
            this.u0.setWillNotDraw(false);
            this.u0.setTranslationY(pm.M(51.0f));
            this.u0.setVisibility(4);
            this.u0.setFocusable(true);
            this.u0.setFocusableInTouchMode(true);
            this.u0.setClickable(true);
            this.u0.setPadding(0, pm.M(3.0f), 0, 0);
            this.k0.addView(this.u0, g2i.e(-1, 51, 80));
            new d16(this.j0, false, new hu(this, (byte) 0));
            ImageView imageView = new ImageView(this.P);
            this.v0 = imageView;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            this.v0.setImageResource(2131232189);
            ImageView imageView2 = this.v0;
            int i5 = ave.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.s(imageView2, i5, null, mode);
            ImageView imageView3 = this.v0;
            int i6 = ave.t8;
            bwe.R(imageView3, ave.d0(ave.v0(null, i6, false), 1, -1), null, bwe.M(i6), null);
            this.u0.addView(this.v0, g2i.d(48, 48.0f, 53, 0.0f, 0.0f, 48.0f, 0.0f));
            this.v0.setOnClickListener(new iu(this, (byte) 0));
            this.v0.setContentDescription(rf6.M0(2131754774, null));
            ImageView imageView4 = new ImageView(this.P);
            this.w0 = imageView4;
            imageView4.setScaleType(scaleType);
            this.w0.setImageResource(2131232188);
            bwe.s(this.w0, i5, null, mode);
            bwe.R(this.w0, ave.d0(ave.v0(null, i6, false), 1, -1), null, bwe.M(i6), null);
            this.u0.addView(this.w0, g2i.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            this.w0.setOnClickListener(new iu(this, (byte) 1));
            this.w0.setContentDescription(rf6.M0(2131754773, null));
            xo xoVar = new xo(this.P, true, true, true);
            this.x0 = xoVar;
            xoVar.setScaleProperty(0.6f);
            this.x0.b(0.4f, 350L, t43.h);
            bwe.U(this.x0, i5, null);
            this.x0.setTextSize(pm.M(15.0f));
            this.x0.setTypeface(pm.o());
            this.x0.setGravity(3);
            this.x0.getDrawable().N = pm.q.x;
            this.u0.addView(this.x0, g2i.d(-2, -2.0f, 19, 18.0f, 0.0f, 108.0f, 0.0f));
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.i0 = layoutParams;
            layoutParams.height = -1;
            layoutParams.format = -3;
            layoutParams.width = -1;
            layoutParams.gravity = 51;
            layoutParams.type = 98;
            layoutParams.softInputMode = 48;
            layoutParams.flags = 131072;
            if (this.O == null) {
                v0 = ave.v0(null, ave.U6, true);
            } else {
                v0 = ave.v0(null, ave.U6, false);
            }
            if (pm.B(v0) >= 0.721f && Build.VERSION.SDK_INT >= 26) {
                i2 = 1808;
            } else {
                i2 = 1792;
            }
            this.C0.setColor(v0);
            this.D0 = true;
            WindowManager.LayoutParams layoutParams2 = this.i0;
            layoutParams2.systemUiVisibility = i2;
            layoutParams2.flags |= -2147417856;
            if (Build.VERSION.SDK_INT >= 28) {
                layoutParams2.layoutInDisplayCutoutMode = 1;
            }
            ate ateVar = new ate();
            this.T0 = ateVar;
            ateVar.Q(this.y0[0].b);
            if (gg7.w1(this.b0).o4.w()) {
                this.T0.k0 = new ju(this);
            }
            ate ateVar2 = this.T0;
            ateVar2.z0 = this.y0[0].d;
            ateVar2.D = new iv(this, (byte) 0);
            this.k0.addView(ateVar2.m(activity));
            a aVar2 = this.k0;
            mj8 mj8Var = new mj8(aVar2, aVar2);
            this.V0 = mj8Var;
            mj8Var.F = new ju(this);
            mj8Var.E = new dig(this);
            this.p0.setColor(ave.v0(null, ave.yl, false));
            e0(this);
            return;
        }
        e0(this);
        Q();
    }

    public final void X(String str) {
        String str2;
        if (this.P == null) {
            return;
        }
        sy0 sy0Var = this.M;
        if (sy0Var != null) {
            sy0Var.dismiss();
            this.M = null;
        }
        sy0 j = qp8.j(this.P, false, 1, null);
        try {
            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e) {
            qe4.g(e, true);
            str2 = str;
        }
        j.R = str2;
        j.S = false;
        j.T = true;
        CharSequence[] charSequenceArr = {rf6.M0(2131747349, null), rf6.M0(2131751690, null)};
        cj cjVar = new cj(this, str, (byte) 1);
        j.O = charSequenceArr;
        j.N = cjVar;
        j.J0 = new vu(this, (byte) 1);
        Y(j);
    }

    public final void Y(sy0 sy0Var) {
        if (this.P != null) {
            try {
                sy0 sy0Var2 = this.o0;
                if (sy0Var2 != null) {
                    sy0Var2.dismiss();
                    this.o0 = null;
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            try {
                this.o0 = sy0Var;
                sy0Var.setCanceledOnTouchOutside(true);
                this.o0.setOnDismissListener(new vu(this, (byte) 0));
                sy0Var.show();
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public final void Z(boolean z) {
        pm.r(this.n0);
        gv gvVar = this.l0;
        if (z) {
            gvVar.h0.a(false, 0.0f);
            this.l0.h0.a(true, 0.3f);
            pm.i3(this.n0, 100L);
            return;
        }
        gvVar.h0.a(true, 1.0f);
    }

    @Override
    public final void a(iy iyVar, ose oseVar) {
        String str;
        String str2;
        ba6 ba6Var;
        String lowerCase;
        if (oseVar != null && (str = oseVar.b) != null) {
            sy0 sy0Var = this.M;
            fv fvVar = null;
            if (sy0Var != null) {
                sy0Var.dismiss();
                this.M = null;
            }
            int lastIndexOf = str.lastIndexOf(35);
            boolean z = false;
            if (lastIndexOf != -1) {
                boolean isEmpty = TextUtils.isEmpty(iyVar.I.cached_page.url);
                tcd tcdVar = iyVar.I;
                if (!isEmpty) {
                    lowerCase = tcdVar.cached_page.url.toLowerCase();
                } else {
                    lowerCase = tcdVar.url.toLowerCase();
                }
                try {
                    str2 = URLDecoder.decode(str.substring(lastIndexOf + 1), "UTF-8");
                } catch (Exception unused) {
                    str2 = "";
                }
                if (lastIndexOf == 0 || str.toLowerCase().contains(lowerCase)) {
                    z = true;
                    T(str2, true);
                }
            } else {
                str2 = null;
            }
            if (!z) {
                gx gxVar = this.d;
                if (gxVar != null && (ba6Var = this.b) != null) {
                    fvVar = new fv(this, gxVar, ba6Var);
                }
                O(str, str2, fvVar);
            }
        }
    }

    public final void a0() {
        LaunchActivity launchActivity;
        FrameLayout frameLayout;
        if (this.a0 && (launchActivity = LaunchActivity.N1) != null && !launchActivity.isFinishing()) {
            boolean e = this.y0[0].e();
            k[] kVarArr = this.y0;
            if (e) {
                if (kVarArr[0].getWebView() != null) {
                    frameLayout = this.y0[0].f;
                } else {
                    return;
                }
            } else {
                k kVar = kVarArr[0];
                tcd tcdVar = kVar.c.I;
                frameLayout = kVar;
                if (tcdVar == null) {
                    return;
                }
            }
            new j41(frameLayout, null).G(2131623982, 4, pm.S2(rf6.M0(2131752817, null), -1, 0, new ku(this, (byte) 8), null)).k(true);
        }
    }

    @Override
    public final boolean b(iy iyVar, wjc wjcVar) {
        int indexOf;
        List list;
        org.telegram.ui.ActionBar.e eVar = this.Q;
        if (eVar != null && eVar.getParentActivity() != null) {
            if ((wjcVar instanceof wlc) && !hy.g(iyVar.I, wjcVar)) {
                list = Collections.singletonList(wjcVar);
                indexOf = 0;
            } else {
                ArrayList arrayList = new ArrayList(iyVar.f);
                indexOf = iyVar.f.indexOf(wjcVar);
                list = arrayList;
            }
            PhotoViewer q0 = PhotoViewer.q0();
            q0.U1(null, this.Q, null);
            if (q0.n1(null, null, null, null, null, null, null, indexOf, new jx(this, list), null, 0L, 0L, 0L, true, new px(this, iyVar.I, list), null)) {
                k();
                return true;
            }
        }
        return false;
    }

    public final void b0(boolean z) {
        float f;
        this.u0.setVisibility(0);
        ValueAnimator valueAnimator = this.c1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.d1;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.c1 = ofFloat;
        ofFloat.addUpdateListener(new su(this, (byte) 1));
        this.c1.addListener(new a8(this, z, (byte) 2));
        this.c1.setDuration(320L);
        this.c1.setInterpolator(t43.h);
        this.c1.start();
    }

    public final void c0(int i, Object obj, boolean z) {
        int M;
        int i2;
        int i3;
        int i4;
        int color;
        int v0;
        int v02;
        boolean z2;
        boolean z3;
        if (obj != null) {
            if (((obj instanceof tcd) && ((tcd) obj).cached_page != null) || (obj instanceof ex)) {
                int i5 = 1;
                if (!z && i != 0) {
                    k[] kVarArr = this.y0;
                    k kVar = kVarArr[1];
                    kVarArr[1] = kVarArr[0];
                    kVarArr[0] = kVar;
                    this.l0.i();
                    this.e1.a(this.y0[0].getBackgroundColor(), true);
                    this.f1.a(this.y0[1].getBackgroundColor(), true);
                    wx wxVar = this.O;
                    if (wxVar != null) {
                        wxVar.z();
                    }
                    int indexOfChild = this.k0.indexOfChild(this.y0[0]);
                    int indexOfChild2 = this.k0.indexOfChild(this.y0[1]);
                    if (i == 1) {
                        if (indexOfChild < indexOfChild2) {
                            this.k0.removeView(this.y0[0]);
                            this.k0.addView(this.y0[0], indexOfChild2);
                        }
                    } else if (indexOfChild2 < indexOfChild) {
                        this.k0.removeView(this.y0[0]);
                        this.k0.addView(this.y0[0], indexOfChild);
                    }
                    this.z0 = new AnimatorSet();
                    this.y0[0].setVisibility(0);
                    if (i == 1) {
                        i4 = 0;
                    } else {
                        i4 = 1;
                    }
                    k kVar2 = this.y0[i4];
                    if (this.O == null) {
                        color = 0;
                    } else {
                        color = this.p0.getColor();
                    }
                    kVar2.setBackgroundColor(color);
                    this.y0[i4].setLayerType(2, null);
                    if (i == 1) {
                        k kVar3 = this.y0[0];
                        Point point = pm.q;
                        kVar3.setTranslationX(point.x);
                        this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[0], View.TRANSLATION_X, point.x, 0.0f));
                    } else if (i == -1) {
                        this.y0[0].setTranslationX(0.0f);
                        this.z0.playTogether(ObjectAnimator.ofFloat(this.y0[1], View.TRANSLATION_X, 0.0f, pm.q.x));
                    }
                    this.z0.setDuration(320L);
                    this.z0.setInterpolator(t43.h);
                    this.z0.addListener(new c(this, i4));
                    this.j0.f = true;
                    gv gvVar = this.l0;
                    k kVar4 = this.y0[0];
                    if (kVar4 != null && oia.q0) {
                        v0 = kVar4.getBackgroundColor();
                    } else {
                        v0 = ave.v0(null, ave.yl, false);
                    }
                    gvVar.setMenuColors(v0);
                    gv gvVar2 = this.l0;
                    k kVar5 = this.y0[0];
                    if (kVar5 != null && oia.q0) {
                        v02 = kVar5.getActionBarColor();
                    } else {
                        v02 = ave.v0(null, ave.yl, false);
                    }
                    gvVar2.d(v02, true);
                    gv gvVar3 = this.l0;
                    k kVar6 = this.y0[0];
                    if (kVar6 != null && kVar6.d()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    gvVar3.setIsTonsite(z2);
                    gv gvVar4 = this.l0;
                    k kVar7 = this.y0[0];
                    if (kVar7 != null && kVar7.c()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gvVar4.setIsLocal(z3);
                    AnimatorSet animatorSet = this.z0;
                    Objects.requireNonNull(animatorSet);
                    pm.h3(new mu(animatorSet, (byte) 0));
                }
                if (!z) {
                    this.T0.e(true);
                }
                iy iyVar = this.y0[z ? 1 : 0].c;
                if (z) {
                    obj = c50.g(2, this.h0);
                }
                this.y0[z ? 1 : 0].a();
                if (obj instanceof tcd) {
                    tcd tcdVar = (tcd) obj;
                    this.y0[z ? 1 : 0].setWeb(null);
                    this.y0[z ? 1 : 0].setType(0);
                    vjc vjcVar = tcdVar.cached_page;
                    iyVar.K = vjcVar.rtl;
                    iyVar.I = tcdVar;
                    int size = vjcVar.blocks.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        wjc wjcVar = tcdVar.cached_page.blocks.get(i6);
                        if (i6 == 0) {
                            wjcVar.first = true;
                            if (wjcVar instanceof lkc) {
                                lkc lkcVar = (lkc) wjcVar;
                                urc t = t(0, lkcVar);
                                urc t2 = t(1, lkcVar);
                                if (((t != null && !(t instanceof isc)) || (t2 != null && !(t2 instanceof isc))) && size > 1) {
                                    wjc wjcVar2 = tcdVar.cached_page.blocks.get(1);
                                    if (wjcVar2 instanceof ikc) {
                                        iyVar.J = (ikc) wjcVar2;
                                    }
                                }
                            }
                        } else if (i6 == 1 && iyVar.J != null) {
                        }
                        if (i6 == size - 1) {
                            i3 = i6;
                        } else {
                            i3 = 0;
                        }
                        iyVar.F(iyVar, wjcVar, 0, 0, i3);
                    }
                    iyVar.f();
                    if (this.h0.size() != 1 && i != -1) {
                        l86 l86Var = this.y0[z ? 1 : 0].d;
                        wx wxVar2 = this.O;
                        if (wxVar2 == null) {
                            i5 = 0;
                        }
                        if (wxVar2 != null) {
                            i2 = pm.M(32.0f);
                        } else {
                            i2 = 0;
                        }
                        l86Var.g1(i5, i2);
                    } else {
                        SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("articles", 0);
                        String str = "article" + tcdVar.id;
                        int i7 = sharedPreferences.getInt(str, -1);
                        boolean z4 = sharedPreferences.getBoolean(str.concat("r"), true);
                        Point point2 = pm.q;
                        if (point2.x <= point2.y) {
                            i5 = 0;
                        }
                        if (z4 == i5) {
                            M = sharedPreferences.getInt(str.concat("o"), 0) - this.y0[z ? 1 : 0].b.getPaddingTop();
                        } else {
                            M = pm.M(10.0f);
                        }
                        if (i7 != -1) {
                            this.y0[z ? 1 : 0].d.g1(i7, M);
                        }
                    }
                } else if (obj instanceof ex) {
                    this.y0[z ? 1 : 0].setType(1);
                    this.y0[z ? 1 : 0].f();
                    this.y0[z ? 1 : 0].setWeb((ex) obj);
                }
                if (!z) {
                    j(null);
                }
                g0(false);
                d0();
            }
        }
    }

    public final void d(int i, String str) {
        S();
        cz0 cz0Var = new cz0();
        cz0Var.x = str;
        this.h0.add(cz0Var);
        this.l0.h(false);
        c0(i, cz0Var, false);
    }

    public final void d0() {
        k[] kVarArr;
        k kVar;
        float translationX;
        boolean z;
        boolean z2;
        k kVar2;
        float f;
        boolean z3;
        boolean z4;
        if (this.l0 != null && (kVar = (kVarArr = this.y0)[0]) != null && kVarArr[1] != null) {
            int visibility = kVar.getVisibility();
            float f2 = 0.0f;
            if (visibility != 0) {
                translationX = 0.0f;
            } else {
                translationX = 1.0f - (this.y0[0].getTranslationX() / this.y0[0].getWidth());
            }
            float f3 = 1.0f - translationX;
            gv gvVar = this.l0;
            gvVar.d[0] = this.y0[0].getProgress();
            gvVar.invalidate();
            gv gvVar2 = this.l0;
            gvVar2.d[1] = this.y0[1].getProgress();
            gvVar2.invalidate();
            this.l0.setTransitionProgress(f3);
            gv gvVar3 = this.l0;
            if (!gvVar3.d0 && !gvVar3.a0) {
                ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                if (articleViewer$WindowView.e || articleViewer$WindowView.f) {
                    boolean G = G();
                    ArrayList arrayList = this.h0;
                    if (!G && arrayList.size() <= 1) {
                        this.l0.T.a();
                        this.l0.setBackButtonCached(false);
                    } else {
                        if (!this.y0[0].s && arrayList.size() <= 1) {
                            f = 0.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (this.y0[1].s || arrayList.size() > 2) {
                            f2 = 1.0f;
                        }
                        float V1 = pm.V1(f, f2, f3);
                        this.l0.Q.c(false, 1.0f - V1);
                        this.l0.T.a();
                        gv gvVar4 = this.l0;
                        if (V1 > 0.5f) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        gvVar4.setBackButtonCached(z3);
                    }
                    this.l0.setHasForward(this.y0[0].w);
                    this.l0.setIsLocal(this.y0[0].c());
                    gv gvVar5 = this.l0;
                    if (this.y0[0].getWebView() != null && this.y0[0].getWebView().b) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    gvVar5.setIsLoaded(z4);
                }
            }
            gv gvVar6 = this.l0;
            int actionBarColor = this.y0[0].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView2 = this.j0;
            if (!articleViewer$WindowView2.e && !articleViewer$WindowView2.f) {
                z = false;
            } else {
                z = true;
            }
            gvVar6.b(0, this.e1.a(actionBarColor, z));
            gv gvVar7 = this.l0;
            int actionBarColor2 = this.y0[1].getActionBarColor();
            ArticleViewer$WindowView articleViewer$WindowView3 = this.j0;
            if (!articleViewer$WindowView3.e && !articleViewer$WindowView3.f) {
                z2 = false;
            } else {
                z2 = true;
            }
            gvVar7.b(1, this.f1.a(actionBarColor2, z2));
            this.l0.d(en2.f(f3, this.y0[0].getActionBarColor(), this.y0[1].getActionBarColor()), false);
            gv gvVar8 = this.l0;
            int i = (translationX > 0.5f ? 1 : (translationX == 0.5f ? 0 : -1));
            k[] kVarArr2 = this.y0;
            if (i > 0) {
                kVar2 = kVarArr2[0];
            } else {
                kVar2 = kVarArr2[1];
            }
            gvVar8.setMenuType(kVar2.a);
            wx wxVar = this.O;
            if (wxVar != null) {
                wxVar.c.invalidate();
                return;
            }
            ArticleViewer$WindowView articleViewer$WindowView4 = this.j0;
            if (articleViewer$WindowView4 != null) {
                articleViewer$WindowView4.invalidate();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lv lvVar;
        z77 messageObject;
        if (i == ws7.j2) {
            z77 z77Var = (z77) objArr[0];
            if (this.y0 != null) {
                int i3 = 0;
                while (true) {
                    k[] kVarArr = this.y0;
                    if (i3 < kVarArr.length) {
                        int childCount = kVarArr[i3].b.getChildCount();
                        for (int i4 = 0; i4 < childCount; i4++) {
                            View childAt = this.y0[i3].b.getChildAt(i4);
                            if (childAt instanceof lv) {
                                ((lv) childAt).a(true);
                            }
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        } else if (i != ws7.h2 && i != ws7.i2) {
            if (i == ws7.g2) {
                Integer num = (Integer) objArr[0];
                if (this.y0 != null) {
                    int i5 = 0;
                    while (true) {
                        k[] kVarArr2 = this.y0;
                        if (i5 < kVarArr2.length) {
                            int childCount2 = kVarArr2[i5].b.getChildCount();
                            int i6 = 0;
                            while (true) {
                                if (i6 < childCount2) {
                                    View childAt2 = this.y0[i5].b.getChildAt(i6);
                                    if ((childAt2 instanceof lv) && (messageObject = (lvVar = (lv) childAt2).getMessageObject()) != null && messageObject.j1() == num.intValue()) {
                                        z77 z77Var2 = MediaController.x().y0;
                                        if (z77Var2 != null) {
                                            messageObject.b0 = z77Var2.b0;
                                            messageObject.i0 = z77Var2.i0;
                                            messageObject.j0 = z77Var2.j0;
                                            lvVar.b();
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            i5++;
                        } else {
                            return;
                        }
                    }
                }
            } else if (i == ws7.r4 && this.y0 != null) {
                int i7 = 0;
                while (true) {
                    k[] kVarArr3 = this.y0;
                    if (i7 < kVarArr3.length) {
                        int childCount3 = kVarArr3[i7].b.getChildCount();
                        for (int i8 = 0; i8 < childCount3; i8++) {
                            View childAt3 = this.y0[i7].b.getChildAt(i8);
                            if (childAt3 instanceof zw) {
                                ((zw) childAt3).e.invalidate();
                            } else {
                                childAt3.invalidate();
                            }
                        }
                        i7++;
                    } else {
                        return;
                    }
                }
            }
        } else if (this.y0 != null) {
            int i9 = 0;
            while (true) {
                k[] kVarArr4 = this.y0;
                if (i9 < kVarArr4.length) {
                    int childCount4 = kVarArr4[i9].b.getChildCount();
                    for (int i10 = 0; i10 < childCount4; i10++) {
                        View childAt4 = this.y0[i9].b.getChildAt(i10);
                        if (childAt4 instanceof lv) {
                            lv lvVar2 = (lv) childAt4;
                            if (lvVar2.getMessageObject() != null) {
                                lvVar2.a(true);
                            }
                        }
                    }
                    i9++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean e(tcd tcdVar, String str, int i) {
        S();
        this.h0.add(tcdVar);
        this.l0.h(false);
        c0(i, tcdVar, false);
        return T(str, false);
    }

    public final void f0() {
        int i;
        int size;
        boolean z;
        boolean z2;
        float f;
        if (this.y0[0].e()) {
            if (this.y0[0].getWebView() == null) {
                i = 0;
            } else {
                i = this.y0[0].getWebView().getSearchIndex();
            }
            if (this.y0[0].getWebView() == null) {
                size = 0;
            } else {
                size = this.y0[0].getWebView().getSearchCount();
            }
        } else {
            i = this.K;
            size = this.I.size();
        }
        ImageView imageView = this.v0;
        if (size > 0 && i != 0) {
            z = true;
        } else {
            z = false;
        }
        imageView.setEnabled(z);
        ImageView imageView2 = this.w0;
        if (size > 0 && i != size - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        imageView2.setEnabled(z2);
        ImageView imageView3 = this.v0;
        float f2 = 0.5f;
        if (imageView3.isEnabled()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        imageView3.setAlpha(f);
        ImageView imageView4 = this.w0;
        if (imageView4.isEnabled()) {
            f2 = 1.0f;
        }
        imageView4.setAlpha(f2);
        this.x0.a();
        if (size < 0) {
            this.x0.setText("");
            return;
        }
        xo xoVar = this.x0;
        if (size == 0) {
            xoVar.setText(rf6.M0(2131747703, null));
        } else if (size == 1) {
            xoVar.setText(rf6.M0(2131747359, null));
        } else {
            xoVar.setText(String.format(rf6.J0(size, "CountOfResults"), Integer.valueOf(i + 1), Integer.valueOf(size)));
        }
    }

    public final void g0(boolean z) {
        boolean z2;
        boolean z3 = false;
        this.l0.g(0, this.y0[0].getTitle(), z);
        this.l0.f(0, this.y0[0].getSubtitle());
        gv gvVar = this.l0;
        if (this.y0[0].e() && this.y0[0].getWebView() != null && this.y0[0].getWebView().I) {
            z2 = true;
        } else {
            z2 = false;
        }
        gvVar.e(0, z2);
        this.l0.g(1, this.y0[1].getTitle(), z);
        this.l0.f(1, this.y0[1].getSubtitle());
        gv gvVar2 = this.l0;
        if (this.y0[1].e() && this.y0[1].getWebView() != null && this.y0[1].getWebView().I) {
            z3 = true;
        }
        gvVar2.e(1, z3);
    }

    public final void h() {
        this.O0 = false;
        fx fxVar = this.P0;
        if (fxVar != null) {
            this.j0.removeCallbacks(fxVar);
            this.P0 = null;
        }
        fx fxVar2 = this.Q0;
        if (fxVar2 != null) {
            this.j0.removeCallbacks(fxVar2);
            this.Q0 = null;
        }
    }

    public final void j(pu puVar) {
        if (this.N0 == pm.M(56.0f)) {
            if (puVar != null) {
                puVar.run();
                return;
            }
            return;
        }
        ValueAnimator duration = ValueAnimator.ofObject(new IntEvaluator(), Integer.valueOf(this.N0), Integer.valueOf(pm.M(56.0f))).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new su(this, (byte) 0));
        duration.addListener(new g0(puVar, (byte) 13));
        if (puVar != null) {
            duration.setDuration(duration.getDuration() / 2);
        }
        duration.start();
    }

    public final void k() {
        long j;
        cx cxVar;
        mx mxVar = this.y0[0].b;
        if (mxVar != null && this.a0) {
            float measuredHeight = mxVar.getMeasuredHeight() / 2.0f;
            Uri uri = null;
            float f = 0.0f;
            cx cxVar2 = null;
            for (int i = 0; i < mxVar.getChildCount(); i++) {
                View childAt = mxVar.getChildAt(i);
                if (childAt instanceof cx) {
                    float measuredHeight2 = (childAt.getMeasuredHeight() / 2.0f) + childAt.getTop();
                    if (cxVar2 == null || Math.abs(measuredHeight - measuredHeight2) < Math.abs(measuredHeight - f)) {
                        cxVar2 = (cx) childAt;
                        f = measuredHeight2;
                    }
                }
            }
            boolean z = PhotoViewer.q0().f;
            if (z || ((cxVar = this.y) != null && cxVar != cxVar2 && this.x != null)) {
                VideoPlayerHolderBase videoPlayerHolderBase = this.x;
                if (videoPlayerHolderBase != null) {
                    cx cxVar3 = this.y;
                    long j2 = cxVar3.P.video_id;
                    dx a = dx.a(videoPlayerHolderBase, cxVar3);
                    cxVar3.c(a);
                    this.H.k(j2, a);
                    cx cxVar4 = this.y;
                    dx dxVar = cxVar4.Q;
                    if (dxVar != null) {
                        Bitmap bitmap = dxVar.b;
                        if (bitmap != null) {
                            cxVar4.e.d0(bitmap);
                        }
                        this.y.e(false);
                    }
                    this.x.release(null);
                }
                this.x = null;
                this.y = null;
            }
            if (!z && cxVar2 != null) {
                int i2 = cx.c0;
                gm5 gm5Var = cxVar2.a;
                if (cxVar2.S != null && gm5Var.x == null) {
                    gm5Var.x = new bx(cxVar2, (byte) 0).with(cxVar2.n);
                    TLRPC.Document document = cxVar2.S;
                    for (int i3 = 0; i3 < document.attributes.size(); i3++) {
                        if (document.attributes.get(i3) instanceof qvb) {
                            qvb qvbVar = (qvb) document.attributes.get(i3);
                            cxVar2.h.a(qvbVar.w / qvbVar.h, 0);
                        }
                    }
                    tcd tcdVar = cxVar2.b.I;
                    if (tcdVar != null) {
                        uri = yf4.g(((l) gm5Var).b0, tcdVar, document);
                    }
                    if (uri != null) {
                        VideoPlayerHolderBase videoPlayerHolderBase2 = gm5Var.x;
                        dx dxVar2 = cxVar2.Q;
                        if (dxVar2 == null) {
                            j = 0;
                        } else {
                            j = dxVar2.a;
                        }
                        videoPlayerHolderBase2.seekTo(j);
                        gm5Var.x.preparePlayer(uri, true, 1.0f);
                        gm5Var.x.play();
                    }
                }
                this.y = cxVar2;
            }
        }
    }

    public final void l(boolean z, boolean z2) {
        if (this.P != null && !this.Y0 && this.Z) {
            int i = 0;
            if (this.d0 != 0 && Math.abs(this.f0 - System.currentTimeMillis()) >= 500) {
                Runnable runnable = this.e0;
                if (runnable != null) {
                    runnable.run();
                    this.e0 = null;
                }
                this.d0 = (byte) 0;
            }
            if (this.d0 == 0) {
                wx wxVar = this.O;
                if (wxVar != null) {
                    wxVar.a(false);
                    return;
                }
                if (this.T.getVisibility() == 0) {
                    if (this.S != null) {
                        this.T.setVisibility(4);
                        this.W.onCustomViewHidden();
                        this.T.removeView(this.S);
                        this.S = null;
                    } else {
                        n7g n7gVar = this.J0;
                        if (n7gVar != null && n7gVar.a0) {
                            n7gVar.a0 = false;
                            n7gVar.m();
                            n7gVar.l(false);
                        }
                    }
                    if (!z2) {
                        return;
                    }
                }
                if (this.T0.w()) {
                    this.T0.e(false);
                    return;
                }
                gv gvVar = this.l0;
                if (gvVar.a0) {
                    gvVar.h(false);
                } else if (gvVar.d0) {
                    gvVar.k(false);
                } else {
                    if (this.K0 != 0) {
                        ConnectionsManager.getInstance(this.b0).cancelRequest(this.K0, true);
                        this.K0 = 0;
                        Z(false);
                    }
                    if (this.L0 != 0) {
                        ConnectionsManager.getInstance(this.b0).cancelRequest(this.L0, true);
                        this.L0 = 0;
                        Z(false);
                    }
                    S();
                    if (z && !z2) {
                        ArrayList arrayList = this.h0;
                        if (arrayList.size() >= 2) {
                            Object o = of4.o(1, arrayList);
                            if (o instanceof ex) {
                                ((ex) o).a();
                            }
                            if (o instanceof tcd) {
                                x6g.o((tcd) o);
                            }
                            c0(-1, arrayList.get(arrayList.size() - 1), false);
                            return;
                        }
                    }
                    ws7.f(this.b0).n(this, ws7.g2);
                    ws7.f(this.b0).n(this, ws7.h2);
                    ws7.f(this.b0).n(this, ws7.i2);
                    ws7.f(this.b0).n(this, ws7.j2);
                    ws7.f(this.b0).n(this, ws7.r4);
                    s56 s56Var = this.Z0;
                    if (s56Var != null) {
                        s56Var.a();
                        this.Z0 = null;
                    }
                    this.Q = null;
                    try {
                        sy0 sy0Var = this.o0;
                        if (sy0Var != null) {
                            sy0Var.dismiss();
                            this.o0 = null;
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArticleViewer$WindowView articleViewer$WindowView = this.j0;
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(articleViewer$WindowView, property, 0.0f), ObjectAnimator.ofFloat(this.k0, property, 0.0f), ObjectAnimator.ofFloat(this.j0, View.TRANSLATION_X, 0.0f, pm.M(56.0f)));
                    this.d0 = (byte) 2;
                    this.e0 = new ku(this, (byte) 6);
                    animatorSet.setDuration(150L);
                    animatorSet.setInterpolator(this.g0);
                    animatorSet.addListener(new kv(this, (byte) 1));
                    this.f0 = System.currentTimeMillis();
                    this.k0.setLayerType(2, null);
                    animatorSet.start();
                    while (true) {
                        bm6 bm6Var = this.H;
                        if (i < bm6Var.m()) {
                            dx dxVar = (dx) bm6Var.n(i);
                            Bitmap bitmap = dxVar.b;
                            if (bitmap != null) {
                                bitmap.recycle();
                                dxVar.b = null;
                            }
                            i++;
                        } else {
                            bm6Var.b();
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void p() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.h0;
            if (i < arrayList.size()) {
                Object obj = arrayList.get(i);
                if (obj instanceof ex) {
                    k kVar = this.y0[0];
                    if (kVar != null && kVar.O == obj) {
                        ((ex) obj).c(kVar);
                    }
                    k kVar2 = this.y0[1];
                    if (kVar2 != null && kVar2.O == obj) {
                        ((ex) obj).c(kVar2);
                    }
                    ((ex) obj).a();
                } else if (obj instanceof tcd) {
                    x6g.o((tcd) obj);
                }
                i++;
            } else {
                arrayList.clear();
                q();
                return;
            }
        }
    }

    public final void q() {
        ArticleViewer$WindowView articleViewer$WindowView;
        ArrayList arrayList;
        if (this.P != null && (articleViewer$WindowView = this.j0) != null) {
            if (this.O == null) {
                try {
                    if (articleViewer$WindowView.getParent() != null) {
                        ((WindowManager) this.P.getSystemService("window")).removeViewImmediate(this.j0);
                    }
                    this.j0 = null;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
            int i = 0;
            while (true) {
                int size = this.R.size();
                arrayList = this.R;
                if (i >= size) {
                    break;
                }
                ((h) arrayList.get(i)).a(true);
                i++;
            }
            arrayList.clear();
            try {
                this.P.getWindow().clearFlags(128);
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            this.P = null;
            this.Q = null;
            h1 = null;
        }
    }

    public l() {
        this.R = new ArrayList();
        this.c0 = 1;
        this.g0 = new DecelerateInterpolator(1.5f);
        this.h0 = new ArrayList();
        this.A0 = new Paint();
        this.B0 = new Paint();
        this.C0 = new Paint();
        this.E0 = new Paint();
        this.O0 = false;
        this.P0 = null;
        this.Q0 = null;
        this.W0 = new ep(new int[]{ws7.r, ws7.s});
        this.X0 = new ke[2];
        this.b1 = -1;
        ku kuVar = new ku(this, (byte) 1);
        t43 t43Var = t43.h;
        this.e1 = new tm(kuVar, 320L, t43Var);
        this.f1 = new tm(new ku(this, (byte) 4), 320L, t43Var);
        this.N = false;
        this.O = null;
    }
}
