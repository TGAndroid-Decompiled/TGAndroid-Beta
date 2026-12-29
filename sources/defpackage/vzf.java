package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.widget.ImageView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadialProgressView;
public final class vzf extends ViewGroup implements wff, AudioManager.OnAudioFocusChangeListener {
    public String H;
    public String I;
    public String J;
    public String K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public boolean O;
    public long P;
    public boolean Q;
    public float R;
    public int S;
    public boolean T;
    public final Paint U;
    public AsyncTask V;
    public boolean W;
    public final yff a;
    public boolean a0;
    public final bd8 b;
    public boolean b0;
    public final fm8 c;
    public boolean c0;
    public final TextureView d;
    public boolean d0;
    public final ImageView e;
    public final RadialProgressView e0;
    public final ViewGroup f;
    public final ImageView f0;
    public final ImageView g0;
    public Bitmap h;
    public final ImageView h0;
    public AnimatorSet i0;
    public final rzf j0;
    public int k0;
    public int l0;
    public final ozf m0;
    public TextureView n;
    public final zy5 n0;
    public final ozf o0;
    public byte r;
    public boolean s;
    public final szf w;
    public boolean x;
    public String y;
    public static final Pattern p0 = Pattern.compile("(?:youtube(?:-nocookie)?\\.com/(?:[^/\\n\\s]+/\\S+/|(?:v|e(?:mbed)?)/|\\S*?[?&]v=)|youtu\\.be/)([a-zA-Z0-9_-]{11})");
    public static final Pattern q0 = Pattern.compile("https?://(?:(?:www|(player))\\.)?vimeo(pro)?\\.com/(?!(?:channels|album)/[^/?#]+/?(?:$|[?#])|[^/]+/review/|ondemand/)(?:.*?/)?(?:(?:play_redirect_hls|moogaloop\\.swf)\\?clip_id=)?(?:videos?/)?([0-9]+)(?:/[\\da-f]+)?/?(?:[?&].*)?(?:[#].*)?$");
    public static final Pattern r0 = Pattern.compile("(?:coub:|https?://(?:coub\\.com/(?:view|embed|coubs)/|c-cdn\\.coub\\.com/fb-player\\.swf\\?.*\\bcoub(?:ID|id)=))([\\da-z]+)");
    public static final Pattern s0 = Pattern.compile("^https?://(?:www\\.)?aparat\\.com/(?:v/|video/video/embed/videohash/)([a-zA-Z0-9]+)");
    public static final Pattern t0 = Pattern.compile("https?://clips\\.twitch\\.tv/(?:[^/]+/)*([^/?#&]+)");
    public static final Pattern u0 = Pattern.compile("https?://(?:(?:www\\.)?twitch\\.tv/|player\\.twitch\\.tv/\\?.*?\\bchannel=)([^/#?]+)");
    public static final Pattern v0 = Pattern.compile("fileList\\s*=\\s*JSON\\.parse\\('([^']+)'\\)");
    public static final Pattern w0 = Pattern.compile("clipInfo\\s*=\\s*(\\{[^']+\\});");
    public static final Pattern x0 = Pattern.compile("\"sts\"\\s*:\\s*(\\d+)");
    public static final Pattern y0 = Pattern.compile("\"assets\":.+?\"js\":\\s*(\"[^\"]+\")");
    public static final Pattern z0 = Pattern.compile("\\.sig\\|\\|([a-zA-Z0-9$]+)\\(");
    public static final Pattern A0 = Pattern.compile("[\"']signature[\"']\\s*,\\s*([a-zA-Z0-9$]+)\\(");
    public static final Pattern B0 = Pattern.compile("var\\s");
    public static final Pattern C0 = Pattern.compile("return(?:\\s+|$)");
    public static final Pattern D0 = Pattern.compile("[()]");
    public static final Pattern E0 = Pattern.compile(".*?-([a-zA-Z0-9_-]+)(?:/watch_as3|/html5player(?:-new)?|(?:/[a-z]{2}_[A-Z]{2})?/base)?\\.([a-z]+)$");

    public vzf(Activity activity, boolean z, szf szfVar) {
        super(activity);
        this.M = true;
        Paint paint = new Paint();
        this.U = paint;
        this.m0 = new ozf(this, (byte) 0);
        this.n0 = new zy5(this, (byte) 7);
        this.o0 = new ozf(this, (byte) 1);
        setWillNotDraw(false);
        this.w = szfVar;
        paint.setColor(-16777216);
        fm8 fm8Var = new fm8((byte) 1, activity, this);
        this.c = fm8Var;
        addView(fm8Var, euh.e(-1, -1, 17));
        bd8 bd8Var = new bd8(activity, activity);
        this.b = bd8Var;
        final nhf nhfVar = new nhf(this, (byte) 7);
        bd8Var.addJavascriptInterface(new Object(nhfVar) {
            public final nhf a;

            {
                this.a = nhfVar;
            }

            @JavascriptInterface
            public void returnResultToJava(String str) {
                vzf vzfVar = (vzf) this.a.b;
                AsyncTask asyncTask = vzfVar.V;
                if (asyncTask != null && !asyncTask.isCancelled()) {
                    AsyncTask asyncTask2 = vzfVar.V;
                    if (asyncTask2 instanceof uzf) {
                        uzf uzfVar = (uzf) asyncTask2;
                        int i = uzf.f;
                        String[] strArr = uzfVar.c;
                        String str2 = strArr[0];
                        String str3 = uzfVar.d;
                        strArr[0] = str2.replace(str3, "/signature/" + str);
                        uzfVar.b.countDown();
                    }
                }
            }
        }, "JavaScriptInterface");
        WebSettings settings = bd8Var.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        ViewGroup h = szfVar.h();
        this.f = h;
        TextureView textureView = new TextureView(activity);
        this.d = textureView;
        textureView.setPivotX(0.0f);
        textureView.setPivotY(0.0f);
        if (h != null) {
            h.addView(textureView);
            ImageView imageView = new ImageView(activity);
            this.e = imageView;
            imageView.setBackgroundColor(-65536);
            imageView.setPivotX(0.0f);
            imageView.setPivotY(0.0f);
            imageView.setVisibility(4);
            h.addView(imageView);
        } else {
            fm8Var.addView(textureView, euh.e(-1, -1, 17));
        }
        yff yffVar = new yff();
        this.a = yffVar;
        yffVar.N = this;
        yffVar.z0(textureView);
        rzf rzfVar = new rzf(this, activity);
        this.j0 = rzfVar;
        if (h != null) {
            h.addView(rzfVar);
        } else {
            addView(rzfVar, euh.c(-1.0f, -1));
        }
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.e0 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        addView(radialProgressView, euh.e(48, 48, 17));
        ImageView imageView2 = new ImageView(activity);
        this.f0 = imageView2;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        rzfVar.addView(imageView2, euh.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final vzf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vzf vzfVar = this.b;
                switch (b) {
                    case 0:
                        if (vzfVar.x && !vzfVar.W && !vzfVar.d0 && vzfVar.Q) {
                            vzfVar.a0 = !vzfVar.a0;
                            vzfVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        yff yffVar2 = vzfVar.a;
                        if (vzfVar.x && vzfVar.y != null) {
                            if (yffVar2.d == null) {
                                vzfVar.i();
                            }
                            if (yffVar2.c0()) {
                                yffVar2.f0();
                            } else {
                                vzfVar.c0 = false;
                                yffVar2.g0();
                            }
                            vzfVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = vzfVar.f;
                        boolean z2 = vzfVar.M;
                        szf szfVar2 = vzfVar.w;
                        rzf rzfVar2 = vzfVar.j0;
                        fm8 fm8Var2 = vzfVar.c;
                        TextureView textureView2 = vzfVar.d;
                        if (textureView2 != null && szfVar2.i() && !vzfVar.W && !vzfVar.d0 && vzfVar.Q) {
                            vzfVar.d0 = true;
                            if (!vzfVar.b0) {
                                vzfVar.a0 = false;
                                szfVar2.a(true, vzfVar.o0, fm8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) fm8Var2.getParent();
                            if (viewGroup2 != vzfVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(fm8Var2);
                                }
                                vzfVar.addView(fm8Var2, 0, euh.e(-1, -1, 17));
                                fm8Var2.measure(View.MeasureSpec.makeMeasureSpec(vzfVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(vzfVar.getMeasuredHeight() - nm.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = vzfVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                vzfVar.h = null;
                            }
                            vzfVar.W = true;
                            vzfVar.b0 = false;
                            vzfVar.n();
                            vzfVar.o();
                            vzfVar.k();
                            vzfVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                fm8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) rzfVar2.getParent();
                            if (viewGroup3 != vzfVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(rzfVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(rzfVar2);
                                } else {
                                    vzfVar.addView(rzfVar2, 1);
                                }
                            }
                            rzfVar2.d(false, false);
                            szfVar2.a(false, null, fm8Var2.getAspectRatio(), z2);
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = new ImageView(activity);
        this.g0 = imageView3;
        imageView3.setScaleType(scaleType);
        rzfVar.addView(imageView3, euh.e(48, 48, 17));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final vzf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vzf vzfVar = this.b;
                switch (b) {
                    case 0:
                        if (vzfVar.x && !vzfVar.W && !vzfVar.d0 && vzfVar.Q) {
                            vzfVar.a0 = !vzfVar.a0;
                            vzfVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        yff yffVar2 = vzfVar.a;
                        if (vzfVar.x && vzfVar.y != null) {
                            if (yffVar2.d == null) {
                                vzfVar.i();
                            }
                            if (yffVar2.c0()) {
                                yffVar2.f0();
                            } else {
                                vzfVar.c0 = false;
                                yffVar2.g0();
                            }
                            vzfVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = vzfVar.f;
                        boolean z2 = vzfVar.M;
                        szf szfVar2 = vzfVar.w;
                        rzf rzfVar2 = vzfVar.j0;
                        fm8 fm8Var2 = vzfVar.c;
                        TextureView textureView2 = vzfVar.d;
                        if (textureView2 != null && szfVar2.i() && !vzfVar.W && !vzfVar.d0 && vzfVar.Q) {
                            vzfVar.d0 = true;
                            if (!vzfVar.b0) {
                                vzfVar.a0 = false;
                                szfVar2.a(true, vzfVar.o0, fm8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) fm8Var2.getParent();
                            if (viewGroup2 != vzfVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(fm8Var2);
                                }
                                vzfVar.addView(fm8Var2, 0, euh.e(-1, -1, 17));
                                fm8Var2.measure(View.MeasureSpec.makeMeasureSpec(vzfVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(vzfVar.getMeasuredHeight() - nm.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = vzfVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                vzfVar.h = null;
                            }
                            vzfVar.W = true;
                            vzfVar.b0 = false;
                            vzfVar.n();
                            vzfVar.o();
                            vzfVar.k();
                            vzfVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                fm8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) rzfVar2.getParent();
                            if (viewGroup3 != vzfVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(rzfVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(rzfVar2);
                                } else {
                                    vzfVar.addView(rzfVar2, 1);
                                }
                            }
                            rzfVar2.d(false, false);
                            szfVar2.a(false, null, fm8Var2.getAspectRatio(), z2);
                            return;
                        }
                        return;
                }
            }
        });
        if (z) {
            ImageView imageView4 = new ImageView(activity);
            this.h0 = imageView4;
            imageView4.setScaleType(scaleType);
            rzfVar.addView(imageView4, euh.e(56, 48, 53));
            imageView4.setOnClickListener(new View.OnClickListener(this) {
                public final vzf b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    vzf vzfVar = this.b;
                    switch (b) {
                        case 0:
                            if (vzfVar.x && !vzfVar.W && !vzfVar.d0 && vzfVar.Q) {
                                vzfVar.a0 = !vzfVar.a0;
                                vzfVar.l(true);
                                return;
                            }
                            return;
                        case 1:
                            yff yffVar2 = vzfVar.a;
                            if (vzfVar.x && vzfVar.y != null) {
                                if (yffVar2.d == null) {
                                    vzfVar.i();
                                }
                                if (yffVar2.c0()) {
                                    yffVar2.f0();
                                } else {
                                    vzfVar.c0 = false;
                                    yffVar2.g0();
                                }
                                vzfVar.n();
                                return;
                            }
                            return;
                        default:
                            ViewGroup viewGroup = vzfVar.f;
                            boolean z2 = vzfVar.M;
                            szf szfVar2 = vzfVar.w;
                            rzf rzfVar2 = vzfVar.j0;
                            fm8 fm8Var2 = vzfVar.c;
                            TextureView textureView2 = vzfVar.d;
                            if (textureView2 != null && szfVar2.i() && !vzfVar.W && !vzfVar.d0 && vzfVar.Q) {
                                vzfVar.d0 = true;
                                if (!vzfVar.b0) {
                                    vzfVar.a0 = false;
                                    szfVar2.a(true, vzfVar.o0, fm8Var2.getAspectRatio(), z2);
                                    return;
                                }
                                ViewGroup viewGroup2 = (ViewGroup) fm8Var2.getParent();
                                if (viewGroup2 != vzfVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(fm8Var2);
                                    }
                                    vzfVar.addView(fm8Var2, 0, euh.e(-1, -1, 17));
                                    fm8Var2.measure(View.MeasureSpec.makeMeasureSpec(vzfVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(vzfVar.getMeasuredHeight() - nm.M(10.0f), 1073741824));
                                }
                                Bitmap bitmap = vzfVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    vzfVar.h = null;
                                }
                                vzfVar.W = true;
                                vzfVar.b0 = false;
                                vzfVar.n();
                                vzfVar.o();
                                vzfVar.k();
                                vzfVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    fm8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) rzfVar2.getParent();
                                if (viewGroup3 != vzfVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(rzfVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(rzfVar2);
                                    } else {
                                        vzfVar.addView(rzfVar2, 1);
                                    }
                                }
                                rzfVar2.d(false, false);
                                szfVar2.a(false, null, fm8Var2.getAspectRatio(), z2);
                                return;
                            }
                            return;
                    }
                }
            });
        }
        n();
        k();
        m();
        o();
    }

    public static boolean a(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vzf.a(java.lang.String):boolean");
    }

    public static java.lang.String c(android.os.AsyncTask r9, java.lang.String r10, java.util.HashMap r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vzf.c(android.os.AsyncTask, java.lang.String, java.util.HashMap, boolean):java.lang.String");
    }

    public static String d(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            try {
                Matcher matcher = r0.matcher(str);
                if (matcher.find()) {
                    str2 = matcher.group(1);
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    return str2;
                }
            } catch (Exception e) {
                ug4.g(e, true);
                return null;
            }
        }
        return null;
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = p0.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group(1);
    }

    private View getControlView() {
        return this.j0;
    }

    private View getProgressView() {
        return this.e0;
    }

    public final void b() {
        this.a.l0();
        AsyncTask asyncTask = this.V;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.V = null;
        }
        this.b.stopLoading();
    }

    public final boolean f() {
        if (!this.b0 && !this.d0) {
            return false;
        }
        return true;
    }

    public final boolean g(java.lang.String r28, org.telegram.tgnet.TLRPC.Photo r29, java.lang.Object r30, java.lang.String r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vzf.g(java.lang.String, org.telegram.tgnet.TLRPC$Photo, java.lang.Object, java.lang.String, boolean):boolean");
    }

    public View getAspectRatioView() {
        return this.c;
    }

    public View getControlsView() {
        return this.j0;
    }

    public ImageView getTextureImageView() {
        return this.e;
    }

    public TextureView getTextureView() {
        return this.d;
    }

    public String getYoutubeId() {
        return this.K;
    }

    public final void h() {
        rzf rzfVar = this.j0;
        if (rzfVar.getParent() != this) {
            rzfVar.setVisibility(8);
        }
        this.w.e();
    }

    public final void i() {
        String str = this.y;
        if (str != null) {
            String str2 = this.I;
            yff yffVar = this.a;
            if (str2 != null) {
                yffVar.k0(Uri.parse(str), this.H, Uri.parse(this.I), this.J);
            } else {
                yffVar.i0(Uri.parse(str), this.H);
            }
            yffVar.t0(this.s);
            int i = (yffVar.U() > (-9223372036854775807L) ? 1 : (yffVar.U() == (-9223372036854775807L) ? 0 : -1));
            rzf rzfVar = this.j0;
            if (i != 0) {
                rzfVar.b((int) (yffVar.U() / 1000));
            } else {
                rzfVar.b(0);
            }
            k();
            o();
            m();
            rzfVar.invalidate();
            int i2 = this.S;
            if (i2 != -1) {
                yffVar.p0(i2 * 1000, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        float f = 0.0f;
        RadialProgressView radialProgressView = this.e0;
        if (z2) {
            AnimatorSet animatorSet = this.i0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.i0 = animatorSet2;
            if (z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, "alpha", f));
            this.i0.setDuration(150L);
            this.i0.addListener(new fkf(this, (byte) 15));
            this.i0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        radialProgressView.setAlpha(f);
    }

    public final void k() {
        fa4 fa4Var = this.a.d;
        ImageView imageView = this.f0;
        if (fa4Var != null && !this.b0) {
            imageView.setVisibility(0);
            if (!this.a0) {
                imageView.setImageResource(2131231282);
                imageView.setLayoutParams(euh.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
                return;
            }
            imageView.setImageResource(2131231459);
            imageView.setLayoutParams(euh.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 1.0f));
            return;
        }
        imageView.setVisibility(8);
    }

    public final void l(boolean z) {
        ViewGroup viewGroup;
        TextureView textureView = this.d;
        if (textureView == null) {
            return;
        }
        k();
        ViewGroup viewGroup2 = this.f;
        fm8 fm8Var = this.c;
        if (viewGroup2 == null) {
            this.W = true;
            if (!this.a0) {
                if (viewGroup2 != null) {
                    viewGroup2.addView(textureView);
                } else {
                    fm8Var.addView(textureView);
                }
            }
            boolean z2 = this.a0;
            rzf rzfVar = this.j0;
            if (z2) {
                ViewGroup viewGroup3 = (ViewGroup) rzfVar.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(rzfVar);
                }
            } else {
                ViewGroup viewGroup4 = (ViewGroup) rzfVar.getParent();
                if (viewGroup4 != this) {
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(rzfVar);
                    }
                    if (viewGroup2 != null) {
                        viewGroup2.addView(rzfVar);
                    } else {
                        addView(rzfVar, 1);
                    }
                }
            }
            TextureView b = this.w.b(this.j0, this.a0, fm8Var.getAspectRatio(), fm8Var.getVideoRotation(), z);
            this.n = b;
            b.setVisibility(4);
            if (this.a0 && this.n != null && (viewGroup = (ViewGroup) textureView.getParent()) != null) {
                viewGroup.removeView(textureView);
            }
            int i = rzf.M;
            rzfVar.a();
            return;
        }
        if (this.a0) {
            ViewGroup viewGroup5 = (ViewGroup) fm8Var.getParent();
            if (viewGroup5 != null) {
                viewGroup5.removeView(fm8Var);
            }
        } else {
            ViewGroup viewGroup6 = (ViewGroup) fm8Var.getParent();
            if (viewGroup6 != this) {
                if (viewGroup6 != null) {
                    viewGroup6.removeView(fm8Var);
                }
                addView(fm8Var, 0);
            }
        }
        this.w.b(this.j0, this.a0, fm8Var.getAspectRatio(), fm8Var.getVideoRotation(), z);
    }

    public final void m() {
        int i;
        int i2;
        ImageView imageView = this.h0;
        if (imageView == null) {
            return;
        }
        if (this.b0) {
            i = 2131231283;
        } else {
            i = 2131231460;
        }
        imageView.setImageResource(i);
        if (this.a.d != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        if (this.b0) {
            imageView.setLayoutParams(euh.e(40, 40, 53));
        } else {
            imageView.setLayoutParams(euh.e(56, 50, 53));
        }
    }

    public final void n() {
        int i;
        int i2;
        int i3;
        rzf rzfVar = this.j0;
        int i4 = rzf.M;
        rzfVar.a();
        nm.r(this.m0);
        if (!this.a.c0()) {
            boolean z = this.c0;
            ImageView imageView = this.g0;
            boolean z2 = this.b0;
            if (z) {
                if (z2) {
                    i3 = 2131231261;
                } else {
                    i3 = 2131231260;
                }
                imageView.setImageResource(i3);
                return;
            }
            if (z2) {
                i2 = 2131231465;
            } else {
                i2 = 2131231463;
            }
            imageView.setImageResource(i2);
            return;
        }
        ImageView imageView2 = this.g0;
        if (this.b0) {
            i = 2131231462;
        } else {
            i = 2131231461;
        }
        imageView2.setImageResource(i);
        nm.i3(this.m0, 500L);
        if (!this.N) {
            this.N = true;
            ((AudioManager) a.b.getSystemService("audio")).requestAudioFocus(this, 3, 1);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        nm.h3(new o1f(this, i, (byte) 11));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(10.0f), this.U);
    }

    @Override
    public final void onError(yff yffVar, Exception exc) {
        ug4.g(exc, true);
        h();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        fm8 fm8Var = this.c;
        int measuredWidth = (i5 - fm8Var.getMeasuredWidth()) / 2;
        int i6 = i4 - i2;
        int M = ((i6 - nm.M(10.0f)) - fm8Var.getMeasuredHeight()) / 2;
        fm8Var.layout(measuredWidth, M, fm8Var.getMeasuredWidth() + measuredWidth, fm8Var.getMeasuredHeight() + M);
        rzf rzfVar = this.j0;
        if (rzfVar.getParent() == this) {
            rzfVar.layout(0, 0, rzfVar.getMeasuredWidth(), rzfVar.getMeasuredHeight());
        }
        RadialProgressView radialProgressView = this.e0;
        int measuredWidth2 = (i5 - radialProgressView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - radialProgressView.getMeasuredHeight()) / 2;
        radialProgressView.layout(measuredWidth2, measuredHeight, radialProgressView.getMeasuredWidth() + measuredWidth2, radialProgressView.getMeasuredHeight() + measuredHeight);
        rzfVar.a.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(10.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - nm.M(10.0f), 1073741824));
        rzf rzfVar = this.j0;
        if (rzfVar.getParent() == this) {
            rzfVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        this.e0.measure(View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), 1073741824));
        setMeasuredDimension(size, size2);
    }

    @Override
    public final void onRenderedFirstFrame() {
        this.Q = true;
        this.P = System.currentTimeMillis();
        this.j0.invalidate();
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        rzf rzfVar = this.j0;
        yff yffVar = this.a;
        if (i != 2) {
            if (yffVar.U() != -9223372036854775807L) {
                rzfVar.b((int) (yffVar.U() / 1000));
            } else {
                rzfVar.b(0);
            }
        }
        szf szfVar = this.w;
        if (i != 4 && i != 1 && yffVar.c0()) {
            szfVar.g(this, true);
        } else {
            szfVar.g(this, false);
        }
        if (yffVar.c0() && i != 4) {
            n();
        } else if (i == 4) {
            this.c0 = true;
            yffVar.f0();
            yffVar.p0(0L, false);
            n();
            rzfVar.d(true, true);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.W) {
            this.W = false;
            if (this.a0 || this.b0) {
                if (this.b0) {
                    this.r = (byte) 1;
                }
                this.n.setSurfaceTexture(surfaceTexture);
                this.n.setSurfaceTextureListener(this.n0);
                this.n.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (this.r == 2) {
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(4);
                imageView.setImageDrawable(null);
                Bitmap bitmap = this.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.h = null;
                }
            }
            this.d0 = false;
            int i = this.k0;
            int i2 = this.l0;
            this.c.getVideoRotation();
            this.w.f(this.j0, false, i, i2, this.M);
            this.r = (byte) 0;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        fm8 fm8Var = this.c;
        if (fm8Var != null) {
            float f3 = i * f;
            this.k0 = (int) f3;
            this.l0 = i2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / i2;
            }
            fm8Var.a(f2, 0);
            if (this.a0) {
                this.w.d(f2);
            }
        }
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    public final void o() {
    }

    @Override
    public final void onSeekFinished(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }
}
