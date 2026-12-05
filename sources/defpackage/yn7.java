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
public final class yn7 extends View implements evb {
    public float E;
    public final um F;
    public final um G;
    public final hvb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final un e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final u51 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public yn7(Context context, hvb hvbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        un unVar = new un(false, false, false);
        this.e = unVar;
        this.r = new u51(this);
        this.s = -1;
        j63 j63Var = j63.h;
        this.F = new um(this, 0L, 320L, j63Var);
        this.G = new um(this, 0L, 320L, j63Var);
        unVar.setCallback(this);
        unVar.u(-1);
        unVar.b = 17;
        unVar.w(pl.M(16.0f));
        unVar.x(pl.p1("fonts/num.otf"));
        unVar.N = pl.q.x;
        unVar.n(0.65f, 480L, j63Var);
        unVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = hvbVar;
        paint2.setColor(lvb.v0(lvb.Fi, hvbVar));
        imageReceiver.q0(pl.M(6.0f));
        x6f.a(this);
    }

    public final void a(int i, int i2, final lfb lfbVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = lfbVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = lfbVar.O0.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final yn7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        lfb lfbVar2 = lfbVar;
                        final yn7 yn7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(lfbVar2.O0.getPath(), options);
                                lfb.B(options, pl.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(lfbVar2.O0.getPath(), options);
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        yn7 yn7Var2 = yn7Var;
                                        switch (b2) {
                                            case 0:
                                                yn7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                yn7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(lfbVar2.L.getPath(), options2);
                                lfb.B(options2, pl.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(lfbVar2.L.getPath(), options2);
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        yn7 yn7Var2 = yn7Var;
                                        switch (b2) {
                                            case 0:
                                                yn7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                yn7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (lfbVar.K) {
            Bitmap bitmap = lfbVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = lfbVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, lfbVar.N)) {
                    String str2 = lfbVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (lfbVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(pl.M(94.0f), pl.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.f0(bitmap);
        } else {
            File file2 = lfbVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = lfbVar.L.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final yn7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        lfb lfbVar2 = lfbVar;
                        final yn7 yn7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(lfbVar2.O0.getPath(), options);
                                lfb.B(options, pl.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(lfbVar2.O0.getPath(), options);
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        yn7 yn7Var2 = yn7Var;
                                        switch (b2) {
                                            case 0:
                                                yn7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                yn7Var2.b.f0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(lfbVar2.L.getPath(), options2);
                                lfb.B(options2, pl.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(lfbVar2.L.getPath(), options2);
                                pl.e3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        yn7 yn7Var2 = yn7Var;
                                        switch (b2) {
                                            case 0:
                                                yn7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                yn7Var2.b.f0(bitmap2);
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
        imageReceiver.i0(pl.M(2.0f), pl.M(4.0f), pl.M(94.0f), pl.M(112.0f));
        imageReceiver.h(canvas, null);
        Paint paint = this.c;
        paint.setStrokeWidth(pl.M(1.5f));
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = pl.P;
            rectF.set(pl.M(2.0f), pl.M(4.0f), pl.M(96.0f), pl.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), paint);
        }
        this.x = (getWidth() - pl.M(17.163f)) - pl.M(3.0f);
        this.y = pl.M(3.0f) + pl.M(17.833f);
        this.E = pl.M(12.833f);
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
        canvas.drawCircle(this.x, this.y, this.E - pl.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            un unVar = this.e;
            unVar.o(f - f2, f3, f + f2, f3);
            unVar.C = (int) (d2 * 255.0f);
            unVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - pl.M(14.0f) && motionEvent.getX() <= this.x + pl.M(14.0f) && motionEvent.getY() >= this.y - pl.M(14.0f) && motionEvent.getY() <= this.y + pl.M(14.0f)) {
            z = true;
        } else {
            z = false;
        }
        int action = motionEvent.getAction();
        u51 u51Var = this.r;
        if (action == 0) {
            u51Var.c(z);
        } else if (motionEvent.getAction() == 1) {
            if (u51Var.i && z && (onClickListener = this.n) != null) {
                onClickListener.onClick(this);
            }
            u51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            u51Var.c(false);
        }
        if (u51Var.i || super.onTouchEvent(motionEvent)) {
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
            this.d.setColor(lvb.v0(lvb.Fi, this.a));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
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
