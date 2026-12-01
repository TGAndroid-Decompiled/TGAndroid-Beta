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
public final class z3d extends ViewGroup implements mkc, AudioManager.OnAudioFocusChangeListener {
    public String E;
    public String F;
    public String G;
    public String H;
    public boolean I;
    public final boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public float O;
    public int P;
    public boolean Q;
    public final Paint R;
    public AsyncTask S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final okc a;
    public boolean a0;
    public final d78 b;
    public final RadialProgressView b0;
    public final pg8 c;
    public final ImageView c0;
    public final TextureView d;
    public final ImageView d0;
    public final ImageView e;
    public final ImageView e0;
    public final ViewGroup f;
    public AnimatorSet f0;
    public final v3d g0;
    public Bitmap h;
    public int h0;
    public int i0;
    public final s3d j0;
    public final xu5 k0;
    public final s3d l0;
    public TextureView n;
    public byte r;
    public boolean s;
    public final w3d w;
    public boolean x;
    public String y;
    public static final Pattern m0 = Pattern.compile("(?:youtube(?:-nocookie)?\\.com/(?:[^/\\n\\s]+/\\S+/|(?:v|e(?:mbed)?)/|\\S*?[?&]v=)|youtu\\.be/)([a-zA-Z0-9_-]{11})");
    public static final Pattern n0 = Pattern.compile("https?://(?:(?:www|(player))\\.)?vimeo(pro)?\\.com/(?!(?:channels|album)/[^/?#]+/?(?:$|[?#])|[^/]+/review/|ondemand/)(?:.*?/)?(?:(?:play_redirect_hls|moogaloop\\.swf)\\?clip_id=)?(?:videos?/)?([0-9]+)(?:/[\\da-f]+)?/?(?:[?&].*)?(?:[#].*)?$");
    public static final Pattern o0 = Pattern.compile("(?:coub:|https?://(?:coub\\.com/(?:view|embed|coubs)/|c-cdn\\.coub\\.com/fb-player\\.swf\\?.*\\bcoub(?:ID|id)=))([\\da-z]+)");
    public static final Pattern p0 = Pattern.compile("^https?://(?:www\\.)?aparat\\.com/(?:v/|video/video/embed/videohash/)([a-zA-Z0-9]+)");
    public static final Pattern q0 = Pattern.compile("https?://clips\\.twitch\\.tv/(?:[^/]+/)*([^/?#&]+)");
    public static final Pattern r0 = Pattern.compile("https?://(?:(?:www\\.)?twitch\\.tv/|player\\.twitch\\.tv/\\?.*?\\bchannel=)([^/#?]+)");
    public static final Pattern s0 = Pattern.compile("fileList\\s*=\\s*JSON\\.parse\\('([^']+)'\\)");
    public static final Pattern t0 = Pattern.compile("clipInfo\\s*=\\s*(\\{[^']+\\});");
    public static final Pattern u0 = Pattern.compile("\"sts\"\\s*:\\s*(\\d+)");
    public static final Pattern v0 = Pattern.compile("\"assets\":.+?\"js\":\\s*(\"[^\"]+\")");
    public static final Pattern w0 = Pattern.compile("\\.sig\\|\\|([a-zA-Z0-9$]+)\\(");
    public static final Pattern x0 = Pattern.compile("[\"']signature[\"']\\s*,\\s*([a-zA-Z0-9$]+)\\(");
    public static final Pattern y0 = Pattern.compile("var\\s");
    public static final Pattern z0 = Pattern.compile("return(?:\\s+|$)");
    public static final Pattern A0 = Pattern.compile("[()]");
    public static final Pattern B0 = Pattern.compile(".*?-([a-zA-Z0-9_-]+)(?:/watch_as3|/html5player(?:-new)?|(?:/[a-z]{2}_[A-Z]{2})?/base)?\\.([a-z]+)$");

    public z3d(Activity activity, boolean z, w3d w3dVar) {
        super(activity);
        this.J = true;
        Paint paint = new Paint();
        this.R = paint;
        this.j0 = new s3d(this, (byte) 0);
        this.k0 = new xu5(this, (byte) 6);
        this.l0 = new s3d(this, (byte) 1);
        setWillNotDraw(false);
        this.w = w3dVar;
        paint.setColor(-16777216);
        pg8 pg8Var = new pg8((byte) 1, activity, this);
        this.c = pg8Var;
        addView(pg8Var, uxe.e(-1, -1, 17));
        d78 d78Var = new d78(activity, activity);
        this.b = d78Var;
        final yxb yxbVar = new yxb(this, (byte) 20);
        d78Var.addJavascriptInterface(new Object(yxbVar) {
            public final yxb a;

            {
                this.a = yxbVar;
            }

            @JavascriptInterface
            public void returnResultToJava(String str) {
                z3d z3dVar = (z3d) this.a.b;
                AsyncTask asyncTask = z3dVar.S;
                if (asyncTask != null && !asyncTask.isCancelled()) {
                    AsyncTask asyncTask2 = z3dVar.S;
                    if (asyncTask2 instanceof y3d) {
                        y3d y3dVar = (y3d) asyncTask2;
                        int i = y3d.f;
                        String[] strArr = y3dVar.c;
                        String str2 = strArr[0];
                        String str3 = y3dVar.d;
                        strArr[0] = str2.replace(str3, "/signature/" + str);
                        y3dVar.b.countDown();
                    }
                }
            }
        }, "JavaScriptInterface");
        WebSettings settings = d78Var.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        ViewGroup h = w3dVar.h();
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
            pg8Var.addView(textureView, uxe.e(-1, -1, 17));
        }
        okc okcVar = new okc();
        this.a = okcVar;
        okcVar.K = this;
        okcVar.z0(textureView);
        v3d v3dVar = new v3d(this, activity);
        this.g0 = v3dVar;
        if (h != null) {
            h.addView(v3dVar);
        } else {
            addView(v3dVar, uxe.c(-1.0f, -1));
        }
        RadialProgressView radialProgressView = new RadialProgressView(activity, null);
        this.b0 = radialProgressView;
        radialProgressView.setProgressColor(-1);
        addView(radialProgressView, uxe.e(48, 48, 17));
        ImageView imageView2 = new ImageView(activity);
        this.c0 = imageView2;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        v3dVar.addView(imageView2, uxe.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final z3d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z3d z3dVar = this.b;
                switch (b) {
                    case 0:
                        if (z3dVar.x && !z3dVar.T && !z3dVar.a0 && z3dVar.N) {
                            z3dVar.U = !z3dVar.U;
                            z3dVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        okc okcVar2 = z3dVar.a;
                        if (z3dVar.x && z3dVar.y != null) {
                            if (okcVar2.d == null) {
                                z3dVar.i();
                            }
                            if (okcVar2.c0()) {
                                okcVar2.f0();
                            } else {
                                z3dVar.W = false;
                                okcVar2.g0();
                            }
                            z3dVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = z3dVar.f;
                        boolean z2 = z3dVar.J;
                        w3d w3dVar2 = z3dVar.w;
                        v3d v3dVar2 = z3dVar.g0;
                        pg8 pg8Var2 = z3dVar.c;
                        TextureView textureView2 = z3dVar.d;
                        if (textureView2 != null && w3dVar2.i() && !z3dVar.T && !z3dVar.a0 && z3dVar.N) {
                            z3dVar.a0 = true;
                            if (!z3dVar.V) {
                                z3dVar.U = false;
                                w3dVar2.a(true, z3dVar.l0, pg8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) pg8Var2.getParent();
                            if (viewGroup2 != z3dVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(pg8Var2);
                                }
                                z3dVar.addView(pg8Var2, 0, uxe.e(-1, -1, 17));
                                pg8Var2.measure(View.MeasureSpec.makeMeasureSpec(z3dVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(z3dVar.getMeasuredHeight() - gl.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = z3dVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                z3dVar.h = null;
                            }
                            z3dVar.T = true;
                            z3dVar.V = false;
                            z3dVar.n();
                            z3dVar.o();
                            z3dVar.k();
                            z3dVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                pg8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) v3dVar2.getParent();
                            if (viewGroup3 != z3dVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(v3dVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(v3dVar2);
                                } else {
                                    z3dVar.addView(v3dVar2, 1);
                                }
                            }
                            v3dVar2.d(false, false);
                            w3dVar2.a(false, null, pg8Var2.getAspectRatio(), z2);
                            return;
                        }
                        return;
                }
            }
        });
        ImageView imageView3 = new ImageView(activity);
        this.d0 = imageView3;
        imageView3.setScaleType(scaleType);
        v3dVar.addView(imageView3, uxe.e(48, 48, 17));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final z3d b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z3d z3dVar = this.b;
                switch (b) {
                    case 0:
                        if (z3dVar.x && !z3dVar.T && !z3dVar.a0 && z3dVar.N) {
                            z3dVar.U = !z3dVar.U;
                            z3dVar.l(true);
                            return;
                        }
                        return;
                    case 1:
                        okc okcVar2 = z3dVar.a;
                        if (z3dVar.x && z3dVar.y != null) {
                            if (okcVar2.d == null) {
                                z3dVar.i();
                            }
                            if (okcVar2.c0()) {
                                okcVar2.f0();
                            } else {
                                z3dVar.W = false;
                                okcVar2.g0();
                            }
                            z3dVar.n();
                            return;
                        }
                        return;
                    default:
                        ViewGroup viewGroup = z3dVar.f;
                        boolean z2 = z3dVar.J;
                        w3d w3dVar2 = z3dVar.w;
                        v3d v3dVar2 = z3dVar.g0;
                        pg8 pg8Var2 = z3dVar.c;
                        TextureView textureView2 = z3dVar.d;
                        if (textureView2 != null && w3dVar2.i() && !z3dVar.T && !z3dVar.a0 && z3dVar.N) {
                            z3dVar.a0 = true;
                            if (!z3dVar.V) {
                                z3dVar.U = false;
                                w3dVar2.a(true, z3dVar.l0, pg8Var2.getAspectRatio(), z2);
                                return;
                            }
                            ViewGroup viewGroup2 = (ViewGroup) pg8Var2.getParent();
                            if (viewGroup2 != z3dVar) {
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(pg8Var2);
                                }
                                z3dVar.addView(pg8Var2, 0, uxe.e(-1, -1, 17));
                                pg8Var2.measure(View.MeasureSpec.makeMeasureSpec(z3dVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(z3dVar.getMeasuredHeight() - gl.M(10.0f), 1073741824));
                            }
                            Bitmap bitmap = z3dVar.h;
                            if (bitmap != null) {
                                bitmap.recycle();
                                z3dVar.h = null;
                            }
                            z3dVar.T = true;
                            z3dVar.V = false;
                            z3dVar.n();
                            z3dVar.o();
                            z3dVar.k();
                            z3dVar.m();
                            textureView2.setVisibility(4);
                            if (viewGroup != null) {
                                viewGroup.addView(textureView2);
                            } else {
                                pg8Var2.addView(textureView2);
                            }
                            ViewGroup viewGroup3 = (ViewGroup) v3dVar2.getParent();
                            if (viewGroup3 != z3dVar) {
                                if (viewGroup3 != null) {
                                    viewGroup3.removeView(v3dVar2);
                                }
                                if (viewGroup != null) {
                                    viewGroup.addView(v3dVar2);
                                } else {
                                    z3dVar.addView(v3dVar2, 1);
                                }
                            }
                            v3dVar2.d(false, false);
                            w3dVar2.a(false, null, pg8Var2.getAspectRatio(), z2);
                            return;
                        }
                        return;
                }
            }
        });
        if (z) {
            ImageView imageView4 = new ImageView(activity);
            this.e0 = imageView4;
            imageView4.setScaleType(scaleType);
            v3dVar.addView(imageView4, uxe.e(56, 48, 53));
            imageView4.setOnClickListener(new View.OnClickListener(this) {
                public final z3d b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    z3d z3dVar = this.b;
                    switch (b) {
                        case 0:
                            if (z3dVar.x && !z3dVar.T && !z3dVar.a0 && z3dVar.N) {
                                z3dVar.U = !z3dVar.U;
                                z3dVar.l(true);
                                return;
                            }
                            return;
                        case 1:
                            okc okcVar2 = z3dVar.a;
                            if (z3dVar.x && z3dVar.y != null) {
                                if (okcVar2.d == null) {
                                    z3dVar.i();
                                }
                                if (okcVar2.c0()) {
                                    okcVar2.f0();
                                } else {
                                    z3dVar.W = false;
                                    okcVar2.g0();
                                }
                                z3dVar.n();
                                return;
                            }
                            return;
                        default:
                            ViewGroup viewGroup = z3dVar.f;
                            boolean z2 = z3dVar.J;
                            w3d w3dVar2 = z3dVar.w;
                            v3d v3dVar2 = z3dVar.g0;
                            pg8 pg8Var2 = z3dVar.c;
                            TextureView textureView2 = z3dVar.d;
                            if (textureView2 != null && w3dVar2.i() && !z3dVar.T && !z3dVar.a0 && z3dVar.N) {
                                z3dVar.a0 = true;
                                if (!z3dVar.V) {
                                    z3dVar.U = false;
                                    w3dVar2.a(true, z3dVar.l0, pg8Var2.getAspectRatio(), z2);
                                    return;
                                }
                                ViewGroup viewGroup2 = (ViewGroup) pg8Var2.getParent();
                                if (viewGroup2 != z3dVar) {
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(pg8Var2);
                                    }
                                    z3dVar.addView(pg8Var2, 0, uxe.e(-1, -1, 17));
                                    pg8Var2.measure(View.MeasureSpec.makeMeasureSpec(z3dVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(z3dVar.getMeasuredHeight() - gl.M(10.0f), 1073741824));
                                }
                                Bitmap bitmap = z3dVar.h;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    z3dVar.h = null;
                                }
                                z3dVar.T = true;
                                z3dVar.V = false;
                                z3dVar.n();
                                z3dVar.o();
                                z3dVar.k();
                                z3dVar.m();
                                textureView2.setVisibility(4);
                                if (viewGroup != null) {
                                    viewGroup.addView(textureView2);
                                } else {
                                    pg8Var2.addView(textureView2);
                                }
                                ViewGroup viewGroup3 = (ViewGroup) v3dVar2.getParent();
                                if (viewGroup3 != z3dVar) {
                                    if (viewGroup3 != null) {
                                        viewGroup3.removeView(v3dVar2);
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.addView(v3dVar2);
                                    } else {
                                        z3dVar.addView(v3dVar2, 1);
                                    }
                                }
                                v3dVar2.d(false, false);
                                w3dVar2.a(false, null, pg8Var2.getAspectRatio(), z2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3d.a(java.lang.String):boolean");
    }

    public static java.lang.String c(android.os.AsyncTask r18, java.lang.String r19, java.util.HashMap r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3d.c(android.os.AsyncTask, java.lang.String, java.util.HashMap, boolean):java.lang.String");
    }

    public static String d(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            try {
                Matcher matcher = o0.matcher(str);
                if (matcher.find()) {
                    str2 = matcher.group(1);
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    return str2;
                }
            } catch (Exception e) {
                ae4.g(e, true);
                return null;
            }
        }
        return null;
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = m0.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group(1);
    }

    private View getControlView() {
        return this.g0;
    }

    private View getProgressView() {
        return this.b0;
    }

    public final void b() {
        this.a.l0();
        AsyncTask asyncTask = this.S;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.S = null;
        }
        this.b.stopLoading();
    }

    public final boolean f() {
        if (!this.V && !this.a0) {
            return false;
        }
        return true;
    }

    public final boolean g(java.lang.String r28, org.telegram.tgnet.TLRPC.Photo r29, java.lang.Object r30, java.lang.String r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3d.g(java.lang.String, org.telegram.tgnet.TLRPC$Photo, java.lang.Object, java.lang.String, boolean):boolean");
    }

    public View getAspectRatioView() {
        return this.c;
    }

    public View getControlsView() {
        return this.g0;
    }

    public ImageView getTextureImageView() {
        return this.e;
    }

    public TextureView getTextureView() {
        return this.d;
    }

    public String getYoutubeId() {
        return this.H;
    }

    public final void h() {
        v3d v3dVar = this.g0;
        if (v3dVar.getParent() != this) {
            v3dVar.setVisibility(8);
        }
        this.w.e();
    }

    public final void i() {
        String str = this.y;
        if (str != null) {
            String str2 = this.F;
            okc okcVar = this.a;
            if (str2 != null) {
                okcVar.k0(Uri.parse(str), this.E, Uri.parse(this.F), this.G);
            } else {
                okcVar.i0(Uri.parse(str), this.E);
            }
            okcVar.t0(this.s);
            int i = (okcVar.U() > (-9223372036854775807L) ? 1 : (okcVar.U() == (-9223372036854775807L) ? 0 : -1));
            v3d v3dVar = this.g0;
            if (i != 0) {
                v3dVar.b((int) (okcVar.U() / 1000));
            } else {
                v3dVar.b(0);
            }
            k();
            o();
            m();
            v3dVar.invalidate();
            int i2 = this.P;
            if (i2 != -1) {
                okcVar.p0(i2 * 1000, false);
            }
        }
    }

    public final void j(boolean z, boolean z2) {
        float f = 0.0f;
        RadialProgressView radialProgressView = this.b0;
        if (z2) {
            AnimatorSet animatorSet = this.f0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f0 = animatorSet2;
            if (z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, "alpha", f));
            this.f0.setDuration(150L);
            this.f0.addListener(new hxc(this, (byte) 3));
            this.f0.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        radialProgressView.setAlpha(f);
    }

    public final void k() {
        z74 z74Var = this.a.d;
        ImageView imageView = this.c0;
        if (z74Var != null && !this.V) {
            imageView.setVisibility(0);
            if (!this.U) {
                imageView.setImageResource(2131231279);
                imageView.setLayoutParams(uxe.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 5.0f));
                return;
            }
            imageView.setImageResource(2131231456);
            imageView.setLayoutParams(uxe.d(56, 56.0f, 85, 0.0f, 0.0f, 0.0f, 1.0f));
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
        pg8 pg8Var = this.c;
        if (viewGroup2 == null) {
            this.T = true;
            if (!this.U) {
                if (viewGroup2 != null) {
                    viewGroup2.addView(textureView);
                } else {
                    pg8Var.addView(textureView);
                }
            }
            boolean z2 = this.U;
            v3d v3dVar = this.g0;
            if (z2) {
                ViewGroup viewGroup3 = (ViewGroup) v3dVar.getParent();
                if (viewGroup3 != null) {
                    viewGroup3.removeView(v3dVar);
                }
            } else {
                ViewGroup viewGroup4 = (ViewGroup) v3dVar.getParent();
                if (viewGroup4 != this) {
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(v3dVar);
                    }
                    if (viewGroup2 != null) {
                        viewGroup2.addView(v3dVar);
                    } else {
                        addView(v3dVar, 1);
                    }
                }
            }
            TextureView b = this.w.b(this.g0, this.U, pg8Var.getAspectRatio(), pg8Var.getVideoRotation(), z);
            this.n = b;
            b.setVisibility(4);
            if (this.U && this.n != null && (viewGroup = (ViewGroup) textureView.getParent()) != null) {
                viewGroup.removeView(textureView);
            }
            int i = v3d.J;
            v3dVar.a();
            return;
        }
        if (this.U) {
            ViewGroup viewGroup5 = (ViewGroup) pg8Var.getParent();
            if (viewGroup5 != null) {
                viewGroup5.removeView(pg8Var);
            }
        } else {
            ViewGroup viewGroup6 = (ViewGroup) pg8Var.getParent();
            if (viewGroup6 != this) {
                if (viewGroup6 != null) {
                    viewGroup6.removeView(pg8Var);
                }
                addView(pg8Var, 0);
            }
        }
        this.w.b(this.g0, this.U, pg8Var.getAspectRatio(), pg8Var.getVideoRotation(), z);
    }

    public final void m() {
        int i;
        int i2;
        ImageView imageView = this.e0;
        if (imageView == null) {
            return;
        }
        if (this.V) {
            i = 2131231280;
        } else {
            i = 2131231457;
        }
        imageView.setImageResource(i);
        if (this.a.d != null) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        if (this.V) {
            imageView.setLayoutParams(uxe.e(40, 40, 53));
        } else {
            imageView.setLayoutParams(uxe.e(56, 50, 53));
        }
    }

    public final void n() {
        int i;
        int i2;
        int i3;
        v3d v3dVar = this.g0;
        int i4 = v3d.J;
        v3dVar.a();
        gl.r(this.j0);
        if (!this.a.c0()) {
            boolean z = this.W;
            ImageView imageView = this.d0;
            boolean z2 = this.V;
            if (z) {
                if (z2) {
                    i3 = 2131231258;
                } else {
                    i3 = 2131231257;
                }
                imageView.setImageResource(i3);
                return;
            }
            if (z2) {
                i2 = 2131231462;
            } else {
                i2 = 2131231460;
            }
            imageView.setImageResource(i2);
            return;
        }
        ImageView imageView2 = this.d0;
        if (this.V) {
            i = 2131231459;
        } else {
            i = 2131231458;
        }
        imageView2.setImageResource(i);
        gl.e3(this.j0, 500L);
        if (!this.K) {
            this.K = true;
            ((AudioManager) a.b.getSystemService("audio")).requestAudioFocus(this, 3, 1);
        }
    }

    @Override
    public final void onAudioFocusChange(int i) {
        gl.d3(new kyc(this, i, (byte) 2));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(10.0f), this.R);
    }

    @Override
    public final void onError(okc okcVar, Exception exc) {
        ae4.g(exc, true);
        h();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        pg8 pg8Var = this.c;
        int measuredWidth = (i5 - pg8Var.getMeasuredWidth()) / 2;
        int i6 = i4 - i2;
        int M = ((i6 - gl.M(10.0f)) - pg8Var.getMeasuredHeight()) / 2;
        pg8Var.layout(measuredWidth, M, pg8Var.getMeasuredWidth() + measuredWidth, pg8Var.getMeasuredHeight() + M);
        v3d v3dVar = this.g0;
        if (v3dVar.getParent() == this) {
            v3dVar.layout(0, 0, v3dVar.getMeasuredWidth(), v3dVar.getMeasuredHeight());
        }
        RadialProgressView radialProgressView = this.b0;
        int measuredWidth2 = (i5 - radialProgressView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - radialProgressView.getMeasuredHeight()) / 2;
        radialProgressView.layout(measuredWidth2, measuredHeight, radialProgressView.getMeasuredWidth() + measuredWidth2, radialProgressView.getMeasuredHeight() + measuredHeight);
        v3dVar.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(10.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - gl.M(10.0f), 1073741824));
        v3d v3dVar = this.g0;
        if (v3dVar.getParent() == this) {
            v3dVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        this.b0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), 1073741824));
        setMeasuredDimension(size, size2);
    }

    @Override
    public final void onRenderedFirstFrame() {
        this.N = true;
        this.M = System.currentTimeMillis();
        this.g0.invalidate();
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        v3d v3dVar = this.g0;
        okc okcVar = this.a;
        if (i != 2) {
            if (okcVar.U() != -9223372036854775807L) {
                v3dVar.b((int) (okcVar.U() / 1000));
            } else {
                v3dVar.b(0);
            }
        }
        w3d w3dVar = this.w;
        if (i != 4 && i != 1 && okcVar.c0()) {
            w3dVar.g(this, true);
        } else {
            w3dVar.g(this, false);
        }
        if (okcVar.c0() && i != 4) {
            n();
        } else if (i == 4) {
            this.W = true;
            okcVar.f0();
            okcVar.p0(0L, false);
            n();
            v3dVar.d(true, true);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.T) {
            this.T = false;
            if (this.U || this.V) {
                if (this.V) {
                    this.r = (byte) 1;
                }
                this.n.setSurfaceTexture(surfaceTexture);
                this.n.setSurfaceTextureListener(this.k0);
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
            this.a0 = false;
            int i = this.h0;
            int i2 = this.i0;
            this.c.getVideoRotation();
            this.w.f(this.g0, false, i, i2, this.J);
            this.r = (byte) 0;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        pg8 pg8Var = this.c;
        if (pg8Var != null) {
            float f3 = i * f;
            this.h0 = (int) f3;
            this.i0 = i2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / i2;
            }
            pg8Var.a(f2, 0);
            if (this.U) {
                this.w.d(f2);
            }
        }
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    public final void o() {
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }
}
