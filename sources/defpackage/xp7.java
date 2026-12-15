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
public final class xp7 extends View implements vxb {
    public float E;
    public final gn F;
    public final gn G;
    public final yxb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final io e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final e61 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public xp7(Context context, yxb yxbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        this.r = new e61(this);
        this.s = -1;
        f73 f73Var = f73.h;
        this.F = new gn(this, 0L, 320L, f73Var);
        this.G = new gn(this, 0L, 320L, f73Var);
        ioVar.setCallback(this);
        ioVar.u(-1);
        ioVar.b = 17;
        ioVar.w(bm.M(16.0f));
        ioVar.x(bm.q1("fonts/num.otf"));
        ioVar.N = bm.q.x;
        ioVar.n(0.65f, 480L, f73Var);
        ioVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = yxbVar;
        paint2.setColor(cyb.u0(cyb.xi, yxbVar));
        imageReceiver.q0(bm.M(6.0f));
        r9f.a(this);
    }

    public final void a(int i, int i2, final dib dibVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = dibVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = dibVar.O0.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final xp7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        dib dibVar2 = dibVar;
                        final xp7 xp7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(dibVar2.O0.getPath(), options);
                                dib.B(options, bm.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(dibVar2.O0.getPath(), options);
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        xp7 xp7Var2 = xp7Var;
                                        switch (b2) {
                                            case 0:
                                                xp7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                xp7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(dibVar2.L.getPath(), options2);
                                dib.B(options2, bm.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(dibVar2.L.getPath(), options2);
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        xp7 xp7Var2 = xp7Var;
                                        switch (b2) {
                                            case 0:
                                                xp7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                xp7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (dibVar.K) {
            Bitmap bitmap = dibVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = dibVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, dibVar.N)) {
                    String str2 = dibVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (dibVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(bm.M(94.0f), bm.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.f0(bitmap);
        } else {
            File file2 = dibVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = dibVar.L.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final xp7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        dib dibVar2 = dibVar;
                        final xp7 xp7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(dibVar2.O0.getPath(), options);
                                dib.B(options, bm.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(dibVar2.O0.getPath(), options);
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        xp7 xp7Var2 = xp7Var;
                                        switch (b2) {
                                            case 0:
                                                xp7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                xp7Var2.b.f0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(dibVar2.L.getPath(), options2);
                                dib.B(options2, bm.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(dibVar2.L.getPath(), options2);
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        xp7 xp7Var2 = xp7Var;
                                        switch (b2) {
                                            case 0:
                                                xp7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                xp7Var2.b.f0(bitmap2);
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
        imageReceiver.i0(bm.M(2.0f), bm.M(4.0f), bm.M(94.0f), bm.M(112.0f));
        imageReceiver.h(canvas, null);
        Paint paint = this.c;
        paint.setStrokeWidth(bm.M(1.5f));
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = bm.P;
            rectF.set(bm.M(2.0f), bm.M(4.0f), bm.M(96.0f), bm.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
        }
        this.x = (getWidth() - bm.M(17.163f)) - bm.M(3.0f);
        this.y = bm.M(3.0f) + bm.M(17.833f);
        this.E = bm.M(12.833f);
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
        canvas.drawCircle(this.x, this.y, this.E - bm.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            io ioVar = this.e;
            ioVar.o(f - f2, f3, f + f2, f3);
            ioVar.C = (int) (d2 * 255.0f);
            ioVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - bm.M(14.0f) && motionEvent.getX() <= this.x + bm.M(14.0f) && motionEvent.getY() >= this.y - bm.M(14.0f) && motionEvent.getY() <= this.y + bm.M(14.0f)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction();
        e61 e61Var = this.r;
        if (action == 0) {
            e61Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (e61Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            e61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            e61Var.c(false);
        }
        if (e61Var.i || super.onTouchEvent(motionEvent)) {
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
            this.d.setColor(cyb.u0(cyb.xi, this.a));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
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
