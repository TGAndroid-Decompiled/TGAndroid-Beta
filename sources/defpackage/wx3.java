package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.messenger.BringAppForegroundService;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class wx3 extends vy0 {
    public static wx3 N1;
    public final String A1;
    public int B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public final int G1;
    public final qx3 H1;
    public nm8 I1;
    public View J1;
    public int K1;
    public int L1;
    public final a55 M1;
    public final rx3 h1;
    public final p7d i1;
    public View j1;
    public final FrameLayout k1;
    public WebChromeClient.CustomViewCallback l1;
    public final View m1;
    public final RadialProgressView n1;
    public final Activity o1;
    public final LinearLayout p1;
    public final TextView q1;
    public final kd r1;
    public final ImageView s1;
    public boolean t1;
    public final int[] u1;
    public px3 v1;
    public final int w1;
    public final int x1;
    public final String y1;
    public final boolean z1;

    public wx3(Activity activity, String str, String str2, String str3, String str4, int i, int i2, int i3) {
        super(activity, false);
        float f;
        byte b;
        this.u1 = new int[2];
        this.B1 = -2;
        this.H1 = new qx3(this);
        this.M1 = new a55(this, (byte) 25);
        this.U = true;
        this.t0 = false;
        this.u0 = false;
        this.G1 = i3;
        if (js8.A(activity)) {
            this.o1 = activity;
        }
        this.A1 = str4;
        boolean z = str2 != null && str2.length() > 0;
        this.z1 = z;
        this.y1 = str3;
        this.w1 = i;
        this.x1 = i2;
        if (i == 0 || i2 == 0) {
            Point point = bm.q;
            this.w1 = point.x;
            this.x1 = point.y / 2;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        this.k1 = frameLayout;
        frameLayout.setKeepScreenOn(true);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setFitsSystemWindows(true);
        frameLayout.setOnTouchListener(new m12((byte) 7));
        this.c.addView(frameLayout, k1f.c(-1.0f, -1));
        frameLayout.setVisibility(4);
        kd kdVar = new kd((byte) 17, activity, this);
        this.r1 = kdVar;
        kdVar.setOnTouchListener(new m12((byte) 8));
        this.N = kdVar;
        rx3 rx3Var = new rx3(this, activity, activity, (byte) 0);
        this.h1 = rx3Var;
        rx3Var.getSettings().setJavaScriptEnabled(true);
        rx3Var.getSettings().setDomStorageEnabled(true);
        rx3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        rx3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(rx3Var, true);
        rx3Var.setWebChromeClient(new ov(this, (byte) 1));
        rx3Var.setWebViewClient(new pv(this, (byte) 1));
        kdVar.addView(rx3Var, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        p7d p7dVar = new p7d(activity, true, new sx3(this));
        this.i1 = p7dVar;
        p7dVar.setVisibility(4);
        kdVar.addView(p7dVar, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 74));
        View view = new View(activity);
        this.m1 = view;
        view.setBackgroundColor(-16777216);
        view.setVisibility(4);
        kdVar.addView(view, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, (z ? 22 : 0) + 84));
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.n1 = radialProgressView;
        radialProgressView.setVisibility(4);
        kdVar.addView(radialProgressView, k1f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, ((z ? 22 : 0) + 84) / 2));
        if (z) {
            TextView textView = new TextView(activity);
            f = 18.0f;
            textView.setTextSize(1, 16.0f);
            lxb.X(textView, nwb.j5, null);
            textView.setText(str2);
            textView.setSingleLine(true);
            textView.setTypeface(bm.o());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            kdVar.addView(textView, k1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        } else {
            f = 18.0f;
        }
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, nwb.p5, null);
        textView2.setText(str);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(bm.M(f), 0, bm.M(f), 0);
        kdVar.addView(textView2, k1f.d(-1, -2.0f, 83, 0.0f, 0.0f, 0.0f, 57.0f));
        View view2 = new View(activity);
        lxb.h(nwb.K5, null, view2);
        kdVar.addView(view2, new FrameLayout.LayoutParams(-1, 1, 83));
        ((FrameLayout.LayoutParams) view2.getLayoutParams()).bottomMargin = bm.M(48.0f);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        lxb.h(nwb.h5, null, frameLayout2);
        kdVar.addView(frameLayout2, k1f.e(-1, 48, 83));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        frameLayout2.addView(linearLayout, k1f.e(-2, -1, 53));
        TextView textView3 = new TextView(activity);
        textView3.setTextSize(1, 14.0f);
        int i4 = nwb.o5;
        lxb.X(textView3, i4, null);
        textView3.setGravity(17);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        int i5 = nwb.I5;
        pg0 f0 = nwb.f0(nwb.x0(null, i5, false), 0, -1);
        hxb M = lxb.M(i5);
        textView3.setBackground(f0);
        lxb.j(textView3, f0, null, M, null);
        textView3.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView3.setText(kh6.M0(2131751999, null).toUpperCase());
        textView3.setTypeface(bm.o());
        frameLayout2.addView(textView3, k1f.r(-2, -1, 51));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final wx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                wx3 wx3Var = this.b;
                switch (b2) {
                    case 0:
                        wx3Var.dismiss();
                        return;
                    case 1:
                        rx3 rx3Var2 = wx3Var.h1;
                        nm8 a = pe3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (wx3Var.n1.getVisibility() != 0) {
                            wx3Var.E0(rx3Var2, wx3Var.w1, wx3Var.x1);
                            if (wx3Var.t1) {
                                rx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            wx3Var.b.setTranslationY(0.0f);
                            wx3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wx3Var.y1));
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        Activity activity2 = wx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new hu3((byte) 5));
                        }
                        wx3Var.dismiss();
                        return;
                    default:
                        v11.u(wx3Var.o1, wx3Var.y1);
                        wx3Var.dismiss();
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.p1 = linearLayout2;
        linearLayout2.setVisibility(4);
        frameLayout2.addView(linearLayout2, k1f.e(-2, -1, 17));
        ImageView imageView = new ImageView(activity);
        this.s1 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(kh6.M0(2131754803, null));
        imageView.setEnabled(false);
        imageView.setAlpha(0.5f);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.s(imageView, i4, null, mode);
        pg0 f02 = nwb.f0(nwb.x0(null, i5, false), 0, -1);
        hxb M2 = lxb.M(i5);
        imageView.setBackground(f02);
        lxb.j(imageView, f02, null, M2, null);
        linearLayout2.addView(imageView, k1f.d(48, 48.0f, 51, 0.0f, 0.0f, 4.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final wx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                wx3 wx3Var = this.b;
                switch (b2) {
                    case 0:
                        wx3Var.dismiss();
                        return;
                    case 1:
                        rx3 rx3Var2 = wx3Var.h1;
                        nm8 a = pe3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (wx3Var.n1.getVisibility() != 0) {
                            wx3Var.E0(rx3Var2, wx3Var.w1, wx3Var.x1);
                            if (wx3Var.t1) {
                                rx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            wx3Var.b.setTranslationY(0.0f);
                            wx3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wx3Var.y1));
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        Activity activity2 = wx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new hu3((byte) 5));
                        }
                        wx3Var.dismiss();
                        return;
                    default:
                        v11.u(wx3Var.o1, wx3Var.y1);
                        wx3Var.dismiss();
                        return;
                }
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final wx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                wx3 wx3Var = this.b;
                switch (b2) {
                    case 0:
                        wx3Var.dismiss();
                        return;
                    case 1:
                        rx3 rx3Var2 = wx3Var.h1;
                        nm8 a = pe3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (wx3Var.n1.getVisibility() != 0) {
                            wx3Var.E0(rx3Var2, wx3Var.w1, wx3Var.x1);
                            if (wx3Var.t1) {
                                rx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            wx3Var.b.setTranslationY(0.0f);
                            wx3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wx3Var.y1));
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        Activity activity2 = wx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new hu3((byte) 5));
                        }
                        wx3Var.dismiss();
                        return;
                    default:
                        v11.u(wx3Var.o1, wx3Var.y1);
                        wx3Var.dismiss();
                        return;
                }
            }
        };
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232113);
        imageView2.setContentDescription(kh6.M0(2131751720, null));
        lxb.s(imageView2, i4, null, mode);
        pg0 f03 = nwb.f0(nwb.x0(null, i5, false), 0, -1);
        hxb M3 = lxb.M(i5);
        imageView2.setBackground(f03);
        lxb.j(imageView2, f03, null, M3, null);
        linearLayout2.addView(imageView2, k1f.e(48, 48, 51));
        imageView2.setOnClickListener(onClickListener);
        TextView textView4 = new TextView(activity);
        this.q1 = textView4;
        textView4.setTextSize(1, 14.0f);
        lxb.X(textView4, i4, null);
        textView4.setGravity(17);
        textView4.setSingleLine(true);
        textView4.setEllipsize(truncateAt);
        pg0 f04 = nwb.f0(nwb.x0(null, i5, false), 0, -1);
        hxb M4 = lxb.M(i5);
        textView4.setBackground(f04);
        lxb.j(textView4, f04, null, M4, null);
        textView4.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView4.setText(kh6.M0(2131751725, null).toUpperCase());
        textView4.setTypeface(bm.o());
        linearLayout.addView(textView4, k1f.e(-2, -1, 51));
        textView4.setOnClickListener(onClickListener);
        TextView textView5 = new TextView(activity);
        textView5.setTextSize(1, 14.0f);
        lxb.X(textView5, i4, null);
        textView5.setGravity(17);
        textView5.setSingleLine(true);
        textView5.setEllipsize(truncateAt);
        pg0 f05 = nwb.f0(nwb.x0(null, i5, false), 0, -1);
        hxb M5 = lxb.M(i5);
        textView5.setBackground(f05);
        lxb.j(textView5, f05, null, M5, null);
        textView5.setPadding(bm.M(f), 0, bm.M(f), 0);
        textView5.setText(kh6.M0(2131747464, null).toUpperCase());
        textView5.setTypeface(bm.o());
        linearLayout.addView(textView5, k1f.e(-2, -1, 51));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final wx3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b2 = r2;
                wx3 wx3Var = this.b;
                switch (b2) {
                    case 0:
                        wx3Var.dismiss();
                        return;
                    case 1:
                        rx3 rx3Var2 = wx3Var.h1;
                        nm8 a = pe3.b().a();
                        if (a != null) {
                            a.b();
                            Objects.requireNonNull(view3);
                            bm.g3(new gd(view3, (byte) 2), 300L);
                            return;
                        } else if (wx3Var.n1.getVisibility() != 0) {
                            wx3Var.E0(rx3Var2, wx3Var.w1, wx3Var.x1);
                            if (wx3Var.t1) {
                                rx3Var2.evaluateJavascript("hideControls();", null);
                            }
                            wx3Var.b.setTranslationY(0.0f);
                            wx3Var.F();
                            return;
                        } else {
                            return;
                        }
                    case 2:
                        try {
                            ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wx3Var.y1));
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        Activity activity2 = wx3Var.o1;
                        if (activity2 instanceof LaunchActivity) {
                            ((LaunchActivity) activity2).H0(new hu3((byte) 5));
                        }
                        wx3Var.dismiss();
                        return;
                    default:
                        v11.u(wx3Var.o1, wx3Var.y1);
                        wx3Var.dismiss();
                        return;
                }
            }
        });
        boolean z2 = p7d.a(str4) || p7d.a(str3);
        p7dVar.setVisibility(z2 ? 0 : 4);
        if (z2) {
            l7d l7dVar = p7dVar.g0;
            l7dVar.setVisibility(4);
            b = 0;
            l7dVar.d(false, false);
            p7dVar.j(true, false);
        } else {
            b = 0;
        }
        this.x0 = new tx3(this, z2);
        this.v1 = new px3(b, a.b, this);
        String e = p7d.e(str4);
        if (e != null || !z2) {
            radialProgressView.setVisibility(b);
            rx3Var.setVisibility(b);
            linearLayout2.setVisibility(b);
            if (e != null) {
                view.setVisibility(b);
            }
            textView4.setVisibility(4);
            rx3Var.setKeepScreenOn(true);
            p7dVar.setVisibility(4);
            p7dVar.getControlsView().setVisibility(4);
            p7dVar.getTextureView().setVisibility(4);
            if (p7dVar.getTextureImageView() != null) {
                p7dVar.getTextureImageView().setVisibility(4);
            }
            if (e != null && "disabled".equals(xi7.s1(this.a).n4.T0.f)) {
                imageView.setVisibility(8);
            }
        }
        boolean canDetectOrientation = this.v1.canDetectOrientation();
        px3 px3Var = this.v1;
        if (canDetectOrientation) {
            px3Var.enable();
        } else {
            px3Var.disable();
            this.v1 = null;
        }
        N1 = this;
    }

    public static void D0(e eVar, pa7 pa7Var, xk8 xk8Var, String str, String str2, String str3, String str4, int i, int i2, int i3, boolean z) {
        String str5;
        TLRPC.MessageMedia messageMedia;
        wx3 wx3Var = N1;
        if (wx3Var != null) {
            wx3Var.z0();
        }
        if (pa7Var != null && (messageMedia = pa7Var.k.media) != null && messageMedia.webpage != null) {
            str5 = p7d.e(str4);
        } else {
            str5 = null;
        }
        if (str5 != null) {
            PhotoViewer.r0().T1(null, eVar, null);
            PhotoViewer.r0().m1(pa7Var, null, null, null, null, null, null, 0, xk8Var, null, 0L, 0L, 0L, true, null, Integer.valueOf(i3));
            return;
        }
        wx3 wx3Var2 = new wx3(eVar.getParentActivity(), str, str2, str3, str4, i, i2, i3);
        wx3Var2.g0 = z;
        wx3Var2.h = z;
        wx3Var2.show();
    }

    @Override
    public final boolean A() {
        p7d p7dVar = this.i1;
        if (p7dVar.getVisibility() == 0 && p7dVar.U) {
            return false;
        }
        return true;
    }

    public final void A0() {
        int i;
        ImageView imageView;
        if (this.h1 != null && C0()) {
            if (this.J1 != this.h1) {
                p7d p7dVar = this.i1;
                if (p7dVar.V && (imageView = p7dVar.e0) != null) {
                    imageView.callOnClick();
                    return;
                }
                return;
            }
            if (a.x) {
                try {
                    this.o1.startService(new Intent(a.b, BringAppForegroundService.class));
                } catch (Throwable th) {
                    mf4.g(th, true);
                }
            }
            if (this.t1) {
                this.h1.evaluateJavascript("showControls();", null);
            }
            ViewGroup viewGroup = (ViewGroup) this.h1.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.h1);
            }
            kd kdVar = this.r1;
            rx3 rx3Var = this.h1;
            if (this.z1) {
                i = 22;
            } else {
                i = 0;
            }
            kdVar.addView(rx3Var, 0, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i + 84));
            this.d0 = true;
            show();
            y0();
        }
    }

    @Override
    public final boolean B() {
        if (this.k1.getVisibility() != 0) {
            return true;
        }
        return false;
    }

    public final ee9 B0(boolean z, float f) {
        nm8 nm8Var;
        gp4 gp4Var;
        RectF rectF = new RectF();
        if (!z && (nm8Var = this.I1) != null && (gp4Var = nm8Var.e) != null) {
            gp4Var.g(rectF);
        } else {
            gp4.k(rectF, 1000, Math.round(1000.0f / f));
        }
        ?? obj = new Object();
        obj.a = rectF.left;
        obj.b = rectF.top;
        obj.c = rectF.width();
        obj.d = rectF.height();
        return obj;
    }

    public final boolean C0() {
        nm8 nm8Var = this.I1;
        if (nm8Var != null && nm8Var.g()) {
            return true;
        }
        return false;
    }

    public final void E0(View view, int i, int i2) {
        nm8 a = pe3.b().a();
        if (a != null) {
            a.b();
        }
        this.J1 = view;
        this.K1 = i;
        this.L1 = i2;
        nm8 h = pe3.b().h(this.M1);
        this.I1 = h;
        h.i(this.o1, null, true);
    }

    @Override
    public final void F() {
        super.F();
        px3 px3Var = this.v1;
        if (px3Var != null) {
            px3Var.disable();
            this.v1 = null;
        }
    }

    public final void F0() {
        p7d p7dVar = this.i1;
        View aspectRatioView = p7dVar.getAspectRatioView();
        int[] iArr = this.u1;
        aspectRatioView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] - M();
        if (!p7dVar.f() && !this.E1) {
            TextureView textureView = p7dVar.getTextureView();
            textureView.setTranslationX(iArr[0]);
            textureView.setTranslationY(iArr[1]);
            ImageView textureImageView = p7dVar.getTextureImageView();
            if (textureImageView != null) {
                textureImageView.setTranslationX(iArr[0]);
                textureImageView.setTranslationY(iArr[1]);
            }
        }
        View controlsView = p7dVar.getControlsView();
        if (controlsView.getParent() == this.c) {
            controlsView.setTranslationY(iArr[1]);
        } else {
            controlsView.setTranslationY(0.0f);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        p7d p7dVar = this.i1;
        if (p7dVar.getVisibility() == 0 && p7dVar.x && !p7dVar.f()) {
            int i = configuration.orientation;
            boolean z = p7dVar.U;
            if (i == 2) {
                if (!z && !z) {
                    p7dVar.U = true;
                    p7dVar.m();
                    p7dVar.l(false);
                }
            } else if (z && z) {
                p7dVar.U = false;
                p7dVar.m();
                p7dVar.l(false);
            }
        }
    }

    @Override
    public final void X() {
        int i = this.F1;
        if (i != 0) {
            int i2 = i - 1;
            this.F1 = i2;
            if (i2 == 0) {
                p7d p7dVar = this.i1;
                TextureView textureView = p7dVar.d;
                ImageView imageView = p7dVar.e;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = wd1.a(width, height);
                        p7dVar.h = a;
                        p7dVar.n.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap = p7dVar.h;
                        if (bitmap != null) {
                            bitmap.recycle();
                            p7dVar.h = null;
                        }
                        mf4.g(th, true);
                    }
                    if (p7dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(p7dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                y0();
                return;
            }
            this.c.invalidate();
        }
    }

    @Override
    public final void a0(float f) {
        F0();
    }

    @Override
    public final boolean d0(View view) {
        if (view == this.i1.getControlsView()) {
            F0();
            return false;
        }
        return false;
    }

    @Override
    public final boolean e0(View view) {
        int M;
        p7d p7dVar = this.i1;
        if (view == p7dVar.getControlsView()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = p7dVar.getMeasuredWidth();
            int measuredHeight = p7dVar.getAspectRatioView().getMeasuredHeight();
            if (p7dVar.U) {
                M = 0;
            } else {
                M = bm.M(10.0f);
            }
            layoutParams.height = measuredHeight + M;
        }
        return false;
    }

    public final void y0() {
        nm8 nm8Var = this.I1;
        if (nm8Var != null) {
            this.I1 = null;
            nm8Var.a(new jn0((byte) 10));
            nm8Var.h();
        }
    }

    public final void z0() {
        rx3 rx3Var = this.h1;
        if (rx3Var != null && rx3Var.getVisibility() == 0) {
            this.r1.removeView(rx3Var);
            rx3Var.stopLoading();
            rx3Var.loadUrl("about:blank");
            rx3Var.destroy();
        }
        nm8 nm8Var = this.I1;
        if (nm8Var != null) {
            this.I1 = null;
            nm8Var.b();
        }
        p7d p7dVar = this.i1;
        if (p7dVar != null) {
            p7dVar.b();
        }
        N1 = null;
        F();
    }
}
