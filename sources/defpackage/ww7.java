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
public final class ww7 extends View implements w6c {
    public float H;
    public final io I;
    public final io J;
    public final z6c a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final jp e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final t71 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public ww7(Context context, z6c z6cVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        jp jpVar = new jp(false, false, false);
        this.e = jpVar;
        this.r = new t71(this);
        this.s = -1;
        k93 k93Var = k93.h;
        this.I = new io(this, 0L, 320L, k93Var);
        this.J = new io(this, 0L, 320L, k93Var);
        jpVar.setCallback(this);
        jpVar.u(-1);
        jpVar.b = 17;
        jpVar.w(cn.M(16.0f));
        jpVar.x(cn.r1("fonts/num.otf"));
        jpVar.N = cn.q.x;
        jpVar.n(0.65f, 480L, k93Var);
        jpVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = z6cVar;
        paint2.setColor(d7c.u0(d7c.xi, z6cVar));
        imageReceiver.p0(cn.M(6.0f));
        slf.a(this);
    }

    public final void a(int i, int i2, final crb crbVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = crbVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = crbVar.O0.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final ww7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        crb crbVar2 = crbVar;
                        final ww7 ww7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(crbVar2.O0.getPath(), options);
                                crb.B(options, cn.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(crbVar2.O0.getPath(), options);
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        ww7 ww7Var2 = ww7Var;
                                        switch (b2) {
                                            case 0:
                                                ww7Var2.b.e0(bitmap);
                                                return;
                                            default:
                                                ww7Var2.b.e0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(crbVar2.L.getPath(), options2);
                                crb.B(options2, cn.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(crbVar2.L.getPath(), options2);
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        ww7 ww7Var2 = ww7Var;
                                        switch (b2) {
                                            case 0:
                                                ww7Var2.b.e0(bitmap);
                                                return;
                                            default:
                                                ww7Var2.b.e0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (crbVar.K) {
            Bitmap bitmap = crbVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = crbVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, crbVar.N)) {
                    String str2 = crbVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (crbVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(cn.M(94.0f), cn.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.e0(bitmap);
        } else {
            File file2 = crbVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = crbVar.L.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final ww7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        crb crbVar2 = crbVar;
                        final ww7 ww7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(crbVar2.O0.getPath(), options);
                                crb.B(options, cn.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(crbVar2.O0.getPath(), options);
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        ww7 ww7Var2 = ww7Var;
                                        switch (b2) {
                                            case 0:
                                                ww7Var2.b.e0(bitmap2);
                                                return;
                                            default:
                                                ww7Var2.b.e0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(crbVar2.L.getPath(), options2);
                                crb.B(options2, cn.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(crbVar2.L.getPath(), options2);
                                cn.g3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        ww7 ww7Var2 = ww7Var;
                                        switch (b2) {
                                            case 0:
                                                ww7Var2.b.e0(bitmap2);
                                                return;
                                            default:
                                                ww7Var2.b.e0(bitmap2);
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
        imageReceiver.h0(cn.M(2.0f), cn.M(4.0f), cn.M(94.0f), cn.M(112.0f));
        imageReceiver.g(canvas);
        Paint paint = this.c;
        paint.setStrokeWidth(cn.M(1.5f));
        float e = this.I.e(this.f);
        if (e > 0.0f) {
            RectF rectF = cn.P;
            rectF.set(cn.M(2.0f), cn.M(4.0f), cn.M(96.0f), cn.M(116.0f));
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
        }
        this.x = (getWidth() - cn.M(17.163f)) - cn.M(3.0f);
        this.y = cn.M(3.0f) + cn.M(17.833f);
        this.H = cn.M(12.833f);
        float e2 = this.J.e(this.h);
        float a = this.r.a(0.075f);
        canvas.save();
        canvas.scale(a, a, this.x, this.y);
        int i = (e2 > 0.0f ? 1 : (e2 == 0.0f ? 0 : -1));
        if (i > 0) {
            Paint paint2 = this.d;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawCircle(this.x, this.y, this.H, paint2);
        }
        paint.setAlpha(255);
        canvas.drawCircle(this.x, this.y, this.H - cn.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.H;
            float f3 = this.y;
            jp jpVar = this.e;
            jpVar.o(f - f2, f3, f + f2, f3);
            jpVar.C = (int) (e2 * 255.0f);
            jpVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - cn.M(14.0f) && motionEvent.getX() <= this.x + cn.M(14.0f) && motionEvent.getY() >= this.y - cn.M(14.0f) && motionEvent.getY() <= this.y + cn.M(14.0f)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction();
        t71 t71Var = this.r;
        if (action == 0) {
            t71Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (t71Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            t71Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            t71Var.c(false);
        }
        if (t71Var.i || super.onTouchEvent(motionEvent)) {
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
            this.d.setColor(d7c.u0(d7c.xi, this.a));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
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
