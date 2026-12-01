package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class wm7 extends View implements ssb {
    public float E;
    public final lm F;
    public final lm G;
    public final vsb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final gn e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final h51 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public wm7(Context context, vsb vsbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        gn gnVar = new gn(false, false, false);
        this.e = gnVar;
        this.r = new h51(this);
        this.s = -1;
        q53 q53Var = q53.h;
        this.F = new lm(this, 0L, 320L, q53Var);
        this.G = new lm(this, 0L, 320L, q53Var);
        gnVar.setCallback(this);
        gnVar.u(-1);
        gnVar.b = 17;
        gnVar.w(gl.M(16.0f));
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.N = gl.q.x;
        gnVar.n(0.65f, 480L, q53Var);
        gnVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = vsbVar;
        paint2.setColor(zsb.v0(zsb.Fi, vsbVar));
        imageReceiver.q0(gl.M(6.0f));
        c4f.a(this);
    }

    public final void a(int i, int i2, final zcb zcbVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = zcbVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = zcbVar.O0.getPath();
                Utilities.g.c(new Runnable(this) {
                    public final wm7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        zcb zcbVar2 = zcbVar;
                        final wm7 wm7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(zcbVar2.O0.getPath(), options);
                                zcb.B(options, gl.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(zcbVar2.O0.getPath(), options);
                                gl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        wm7 wm7Var2 = wm7Var;
                                        switch (b2) {
                                            case 0:
                                                wm7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                wm7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(zcbVar2.L.getPath(), options2);
                                zcb.B(options2, gl.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(zcbVar2.L.getPath(), options2);
                                gl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        wm7 wm7Var2 = wm7Var;
                                        switch (b2) {
                                            case 0:
                                                wm7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                wm7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (zcbVar.K) {
            Bitmap bitmap = zcbVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = zcbVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, zcbVar.N)) {
                    String str2 = zcbVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (zcbVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(gl.M(94.0f), gl.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.f0(bitmap);
        } else {
            File file2 = zcbVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = zcbVar.L.getPath();
                Utilities.g.c(new Runnable(this) {
                    public final wm7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        zcb zcbVar2 = zcbVar;
                        final wm7 wm7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(zcbVar2.O0.getPath(), options);
                                zcb.B(options, gl.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(zcbVar2.O0.getPath(), options);
                                gl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        wm7 wm7Var2 = wm7Var;
                                        switch (b2) {
                                            case 0:
                                                wm7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                wm7Var2.b.f0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(zcbVar2.L.getPath(), options2);
                                zcb.B(options2, gl.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(zcbVar2.L.getPath(), options2);
                                gl.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        wm7 wm7Var2 = wm7Var;
                                        switch (b2) {
                                            case 0:
                                                wm7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                wm7Var2.b.f0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        }
    }

    public final void b(boolean z, boolean z2) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (!z2) {
            this.F.a(z);
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(gl.M(2.0f), gl.M(4.0f), gl.M(94.0f), gl.M(112.0f));
        imageReceiver.h(canvas, null);
        Paint paint = this.c;
        paint.setStrokeWidth(gl.M(1.5f));
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = gl.P;
            rectF.set(gl.M(2.0f), gl.M(4.0f), gl.M(96.0f), gl.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
        }
        this.x = (getWidth() - gl.M(17.163f)) - gl.M(3.0f);
        this.y = gl.M(3.0f) + gl.M(17.833f);
        this.E = gl.M(12.833f);
        float d2 = this.G.d(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        int i = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
        if (i > 0) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (d2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.E, paint2);
        }
        paint.setAlpha(255);
        canvas.drawCircle(this.x, this.y, this.E - gl.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            gn gnVar = this.e;
            gnVar.o(f - f2, f3, f + f2, f3);
            gnVar.C = (int) (d2 * 255.0f);
            gnVar.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - gl.M(14.0f) && motionEvent.getX() <= this.x + gl.M(14.0f) && motionEvent.getY() >= this.y - gl.M(14.0f) && motionEvent.getY() <= this.y + gl.M(14.0f)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction();
        h51 h51Var = this.r;
        if (action == 0) {
            h51Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (h51Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            h51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            h51Var.c(false);
        }
        if (h51Var.i || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setOnCheckboxClick(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setPosition(int i) {
        String num;
        if (i < 0) {
            num = "";
        } else {
            num = Integer.toString(i + 1);
        }
        this.e.t(num, true, true);
    }

    @Override
    public final void updateColors() {
        try {
            this.d.setColor(zsb.v0(zsb.Fi, this.a));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.e && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
