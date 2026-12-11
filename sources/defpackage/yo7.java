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
public final class yo7 extends View implements bwb {
    public float E;
    public final fn F;
    public final fn G;
    public final ewb a;
    public final ImageReceiver b;
    public final Paint c;
    public final Paint d;
    public final ho e;
    public boolean f;
    public boolean h;
    public View.OnClickListener n;
    public final e61 r;
    public int s;
    public String w;
    public float x;
    public float y;

    public yo7(Context context, ewb ewbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        ho hoVar = new ho(false, false, false);
        this.e = hoVar;
        this.r = new e61(this);
        this.s = -1;
        r63 r63Var = r63.h;
        this.F = new fn(this, 0L, 320L, r63Var);
        this.G = new fn(this, 0L, 320L, r63Var);
        hoVar.setCallback(this);
        hoVar.u(-1);
        hoVar.b = 17;
        hoVar.w(am.M(16.0f));
        hoVar.x(am.q1("fonts/num.otf"));
        hoVar.N = am.q.x;
        hoVar.n(0.65f, 480L, r63Var);
        hoVar.B = 0.35f;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        this.a = ewbVar;
        paint2.setColor(jwb.w0(jwb.Di, ewbVar));
        imageReceiver.q0(am.M(6.0f));
        n7f.a(this);
    }

    public final void a(int i, int i2, final kgb kgbVar) {
        String str;
        Uri withAppendedId;
        if (this.s != i) {
            this.w = null;
            this.b.f();
            this.s = i;
        }
        this.e.t(Integer.toString(i2 + 1), false, true);
        File file = kgbVar.O0;
        if (file != null) {
            if (!TextUtils.equals(this.w, file.getPath())) {
                this.w = kgbVar.O0.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final yo7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        kgb kgbVar2 = kgbVar;
                        final yo7 yo7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(kgbVar2.O0.getPath(), options);
                                kgb.B(options, am.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(kgbVar2.O0.getPath(), options);
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile;
                                        yo7 yo7Var2 = yo7Var;
                                        switch (b2) {
                                            case 0:
                                                yo7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                yo7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(kgbVar2.L.getPath(), options2);
                                kgb.B(options2, am.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(kgbVar2.L.getPath(), options2);
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap = decodeFile2;
                                        yo7 yo7Var2 = yo7Var;
                                        switch (b2) {
                                            case 0:
                                                yo7Var2.b.f0(bitmap);
                                                return;
                                            default:
                                                yo7Var2.b.f0(bitmap);
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        } else if (kgbVar.K) {
            Bitmap bitmap = kgbVar.M0;
            if (bitmap == null) {
                bitmap = null;
            }
            if (bitmap == null && (str = kgbVar.N) != null && str.startsWith("vthumb://")) {
                if (!TextUtils.equals(this.w, kgbVar.N)) {
                    String str2 = kgbVar.N;
                    this.w = str2;
                    long parseLong = Long.parseLong(str2.substring(9));
                    if (bitmap == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            if (kgbVar.K) {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, parseLong);
                            } else {
                                withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, parseLong);
                            }
                            bitmap = getContext().getContentResolver().loadThumbnail(withAppendedId, new Size(am.M(94.0f), am.M(112.0f)), null);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    return;
                }
            }
            this.b.f0(bitmap);
        } else {
            File file2 = kgbVar.L;
            if (file2 != null && !TextUtils.equals(this.w, file2.getPath())) {
                this.w = kgbVar.L.getPath();
                Utilities.g.b(new Runnable(this) {
                    public final yo7 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        kgb kgbVar2 = kgbVar;
                        final yo7 yo7Var = this.b;
                        switch (b) {
                            case 0:
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(kgbVar2.O0.getPath(), options);
                                kgb.B(options, am.M(94.0f));
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options.inDither = true;
                                options.inJustDecodeBounds = false;
                                final Bitmap decodeFile = BitmapFactory.decodeFile(kgbVar2.O0.getPath(), options);
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile;
                                        yo7 yo7Var2 = yo7Var;
                                        switch (b2) {
                                            case 0:
                                                yo7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                yo7Var2.b.f0(bitmap2);
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = true;
                                BitmapFactory.decodeFile(kgbVar2.L.getPath(), options2);
                                kgb.B(options2, am.M(94.0f));
                                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                options2.inDither = true;
                                options2.inJustDecodeBounds = false;
                                final Bitmap decodeFile2 = BitmapFactory.decodeFile(kgbVar2.L.getPath(), options2);
                                am.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        Bitmap bitmap2 = decodeFile2;
                                        yo7 yo7Var2 = yo7Var;
                                        switch (b2) {
                                            case 0:
                                                yo7Var2.b.f0(bitmap2);
                                                return;
                                            default:
                                                yo7Var2.b.f0(bitmap2);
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
        imageReceiver.i0(am.M(2.0f), am.M(4.0f), am.M(94.0f), am.M(112.0f));
        imageReceiver.h(canvas, null);
        Paint paint = this.c;
        paint.setStrokeWidth(am.M(1.5f));
        float d = this.F.d(this.f);
        if (d > 0.0f) {
            RectF rectF = am.P;
            rectF.set(am.M(2.0f), am.M(4.0f), am.M(96.0f), am.M(116.0f));
            paint.setAlpha((int) (d * 255.0f));
            canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), paint);
        }
        this.x = (getWidth() - am.M(17.163f)) - am.M(3.0f);
        this.y = am.M(3.0f) + am.M(17.833f);
        this.E = am.M(12.833f);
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
        canvas.drawCircle(this.x, this.y, this.E - am.M(1.0f), paint);
        if (i > 0) {
            float f = this.x;
            float f2 = this.E;
            float f3 = this.y;
            ho hoVar = this.e;
            hoVar.o(f - f2, f3, f + f2, f3);
            hoVar.C = (int) (d2 * 255.0f);
            hoVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(98.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(120.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View.OnClickListener onClickListener;
        if (motionEvent.getX() >= this.x - am.M(14.0f) && motionEvent.getX() <= this.x + am.M(14.0f) && motionEvent.getY() >= this.y - am.M(14.0f) && motionEvent.getY() <= this.y + am.M(14.0f)) {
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
            this.d.setColor(jwb.w0(jwb.Di, this.a));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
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
