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
public final class zv7 extends View implements c6c {
    public float H;
    public final hn I;
    public final hn J;
    public final f6c a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final jo e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final v61 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public zv7(Context context, f6c f6cVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        jo joVar = new jo(false, false, false);
        this.e = joVar;
        this.r = new v61(this);
        this.s = -1;
        i83 i83Var = i83.h;
        this.I = new hn(this, 0L, 320L, i83Var);
        this.J = new hn(this, 0L, 320L, i83Var);
        joVar.setCallback(this);
        joVar.u(-1);
        joVar.b = 17;
        joVar.w(cm.M(16.0f));
        joVar.x(cm.q1("fonts/num.otf"));
        joVar.N = cm.q.x;
        joVar.n(0.65f, 480L, i83Var);
        joVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = f6cVar;
        paint2.setColor(j6c.u0(j6c.xi, f6cVar));
        imageReceiver.p0(cm.M(6.0f));
        nkf.a(this);
    }

    public final void a(int i, int i2, final aqb aqbVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = aqbVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = aqbVar.O0.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final zv7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        aqb aqbVar2 = aqbVar;
                        final zv7 zv7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(aqbVar2.O0.getPath(), options);
                                aqb.B(options, cm.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(aqbVar2.O0.getPath(), options);
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        zv7 zv7Var2 = zv7Var;
                                        switch (b2) {
                                            case 0:
                                                zv7Var2.b.e0(bitmap);
                                                return;
                                            default:
                                                zv7Var2.b.e0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(aqbVar2.L.getPath(), options2);
                                aqb.B(options2, cm.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(aqbVar2.L.getPath(), options2);
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        zv7 zv7Var2 = zv7Var;
                                        switch (b2) {
                                            case 0:
                                                zv7Var2.b.e0(bitmap);
                                                return;
                                            default:
                                                zv7Var2.b.e0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (aqbVar.K) {
            Bitmap bitmap = aqbVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = aqbVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, aqbVar.N)) {
                    String str2 = aqbVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (aqbVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(cm.M(94.0f), cm.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.e0(bitmap);
        } else {
            File file2 = aqbVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = aqbVar.L.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final zv7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        aqb aqbVar2 = aqbVar;
                        final zv7 zv7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(aqbVar2.O0.getPath(), options);
                                aqb.B(options, cm.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(aqbVar2.O0.getPath(), options);
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        zv7 zv7Var2 = zv7Var;
                                        switch (b2) {
                                            case 0:
                                                zv7Var2.b.e0(bitmap2);
                                                return;
                                            default:
                                                zv7Var2.b.e0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(aqbVar2.L.getPath(), options2);
                                aqb.B(options2, cm.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(aqbVar2.L.getPath(), options2);
                                cm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        zv7 zv7Var2 = zv7Var;
                                        switch (b2) {
                                            case 0:
                                                zv7Var2.b.e0(bitmap2);
                                                return;
                                            default:
                                                zv7Var2.b.e0(bitmap2);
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
            this.I.a(z);
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(cm.M(2.0f), cm.M(4.0f), cm.M(94.0f), cm.M(112.0f));
        imageReceiver.g(canvas);
        Paint paint = this.c;
        paint.setStrokeWidth(cm.M(1.5f));
        float d = this.I.d(this.f);
        if (d > 0.0f) {
            RectF rectF = cm.P;
            rectF.set(cm.M(2.0f), cm.M(4.0f), cm.M(96.0f), cm.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint);
        }
        this.x = (getWidth() - cm.M(17.163f)) - cm.M(3.0f);
        this.y = cm.M(3.0f) + cm.M(17.833f);
        this.H = cm.M(12.833f);
        float d2 = this.J.d(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        int i = (d2 > 0.0f ? 1 : (d2 == 0.0f ? 0 : -1));
        if (i > 0) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (d2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.H, paint2);
        }
        paint.setAlpha(255);
        canvas.drawCircle(this.x, this.y, this.H - cm.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.H;
            float f3 = this.y;
            jo joVar = this.e;
            joVar.o(f - f2, f3, f + f2, f3);
            joVar.C = (int) (d2 * 255.0f);
            joVar.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - cm.M(14.0f) && motionEvent.getX() <= this.x + cm.M(14.0f) && motionEvent.getY() >= this.y - cm.M(14.0f) && motionEvent.getY() <= this.y + cm.M(14.0f)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction();
        v61 v61Var = this.r;
        if (action == 0) {
            v61Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (v61Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            v61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            v61Var.c(false);
        }
        if (v61Var.i || super.onTouchEvent(motionEvent)) {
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
            this.d.setColor(j6c.u0(j6c.xi, this.a));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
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
