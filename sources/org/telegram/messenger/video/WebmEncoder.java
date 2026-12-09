package org.telegram.messenger.video;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.ui.Components.RLottieNative;
public class WebmEncoder {

    public static class FrameDrawer {
        private final int H;
        private final int W;
        private final Paint bitmapPaint;
        private final Paint clearPaint;
        private final Path clipPath;
        private final int fps;
        private final ArrayList<enc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<enc> arrayList = new ArrayList<>();
            this.mediaEntities = arrayList;
            this.clearPaint = new Paint(1);
            this.bitmapPaint = new Paint(5);
            int i = convertVideoParams.resultWidth;
            this.W = i;
            int i2 = convertVideoParams.resultHeight;
            this.H = i2;
            this.fps = convertVideoParams.framerate;
            Path path = new Path();
            this.clipPath = path;
            path.addRoundRect(new RectF(0.0f, 0.0f, i, i2), i * 0.125f, i2 * 0.125f, Path.Direction.CW);
            this.photo = BitmapFactory.decodeFile(convertVideoParams.videoPath);
            arrayList.addAll(convertVideoParams.mediaEntities);
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                enc encVar = this.mediaEntities.get(i3);
                byte b = encVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(encVar);
                    }
                } else {
                    initStickerEntity(encVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(enc encVar, Bitmap bitmap, int i) {
            if (bitmap != null && encVar != null) {
                if (encVar.s != 0.0f || i != 0) {
                    if (encVar.M == null) {
                        encVar.M = new Canvas(bitmap);
                    }
                    if (encVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * encVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        encVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        encVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, enc encVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            enc encVar2;
            fn fnVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = encVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = encVar.G;
                if (bitmap2 != null && encVar.Y > 0 && encVar.Z > 0) {
                    rLottieNative.c((int) encVar.E, bitmap2, true);
                    Bitmap bitmap3 = encVar.G;
                    if ((encVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(encVar, bitmap3, i);
                    canvas.drawBitmap(encVar.G, encVar.H, this.bitmapPaint);
                    float f = encVar.E + encVar.F;
                    encVar.E = f;
                    if (f >= encVar.D.a[0]) {
                        encVar.E = 0.0f;
                    }
                }
            } else if (encVar.K != null) {
                float f2 = encVar.E;
                int i3 = (int) f2;
                float f3 = f2 + encVar.F;
                encVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    fnVar = encVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    fnVar.r(true);
                    i4--;
                }
                cn cnVar = fnVar.w;
                if (cnVar != null) {
                    bitmap = cnVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, encVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(encVar.G, encVar.H, this.bitmapPaint);
                ArrayList arrayList = encVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < encVar.k.size()) {
                        dnc dncVar = (dnc) encVar.k.get(i2);
                        if (dncVar == null || (encVar2 = dncVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, encVar2, encVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(enc encVar) {
            float f;
            int i = (int) (encVar.f * this.W);
            encVar.Y = i;
            int i2 = (int) (encVar.g * this.H);
            encVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                encVar.Z = i2;
                encVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                encVar.Y = i;
                encVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = encVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    encVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(encVar.j, null, null, null, 0, null);
                    encVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    encVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                encVar.L = false;
                fn fnVar = new fn(new File(encVar.j), true, 0L, 0, null, null, null, 0L, njc.t0, true, 512, 512, null, 0, true);
                encVar.K = fnVar;
                encVar.F = fnVar.d[5] / this.fps;
                encVar.E = 1.0f;
                fnVar.r(true);
            } else {
                String str = encVar.j;
                if (!TextUtils.isEmpty(encVar.t) && (encVar.b & 16) != 0) {
                    str = encVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (encVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                encVar.G = decodeFile;
                if (encVar.a == 2 && decodeFile != null) {
                    encVar.s = bm.M(12.0f) / Math.min(encVar.q, encVar.r);
                    Pair O0 = bm.O0(encVar.j);
                    encVar.e = (float) (encVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = encVar.c;
                        float f3 = encVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = encVar.d;
                        float f6 = encVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        encVar.f = f11;
                        encVar.g = f10;
                        encVar.c = f4 - (f11 / 2.0f);
                        encVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(encVar, encVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / encVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = encVar.g;
                        float f13 = f12 / width;
                        encVar.d = nq1.y(f12, f13, 2.0f, encVar.d);
                        encVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = encVar.f;
                        float f15 = width * f14;
                        encVar.c = nq1.y(f14, f15, 2.0f, encVar.c);
                        encVar.f = f15;
                    }
                }
            }
            setupMatrix(encVar);
        }

        private void initTextEntity(final enc encVar) {
            int i;
            int i2;
            int i3;
            ay3[] ay3VarArr;
            Typeface b;
            final yw3 yw3Var = new yw3(org.telegram.messenger.a.b);
            yw3Var.getPaint().setAntiAlias(true);
            yw3Var.H = false;
            yw3Var.setBackgroundColor(0);
            yw3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            o38 o38Var = encVar.n;
            if (o38Var != null && (b = o38Var.b()) != null) {
                yw3Var.setTypeface(b);
            }
            yw3Var.setTextSize(0, encVar.m);
            SpannableString spannableString = new SpannableString(encVar.j);
            ArrayList arrayList = encVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final dnc dncVar = (dnc) arrayList.get(i4);
                if (dncVar.a != null) {
                    enc encVar2 = new enc();
                    dncVar.b = encVar2;
                    encVar2.j = dncVar.a;
                    encVar2.b = dncVar.c;
                    bn bnVar = new bn(0L, 1.0f, yw3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            enc encVar3 = encVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (yw3Var.getPaddingLeft() + f)) / encVar3.q) * encVar3.f) + encVar.c;
                            float f2 = encVar3.d;
                            enc encVar4 = encVar;
                            float f3 = encVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (yw3Var.getPaddingTop() + i8)) / encVar4.r) * f3) + f2;
                            if (encVar4.e != 0.0f) {
                                float f4 = (encVar4.f / 2.0f) + encVar4.c;
                                float f5 = (f3 / 2.0f) + encVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-encVar.e) * d) - (Math.sin(-encVar.e) * d2))) + f4;
                                paddingTop = (((float) js8.d(-encVar.e, d2, Math.sin(-encVar.e) * d)) * f6) + f5;
                            }
                            enc encVar5 = dncVar.b;
                            float f7 = this.measuredSize;
                            enc encVar6 = encVar;
                            float f8 = (f7 / encVar6.q) * encVar6.f;
                            encVar5.f = f8;
                            float f9 = (f7 / encVar6.r) * encVar6.g;
                            encVar5.g = f9;
                            encVar5.c = paddingLeft - (f8 / 2.0f);
                            encVar5.d = paddingTop - (f9 / 2.0f);
                            encVar5.e = encVar6.e;
                            if (encVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(encVar5);
                            }
                        }
                    };
                    int i6 = dncVar.offset;
                    spannableString.setSpan(bnVar, i6, dncVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = dy3.m(spannableString, yw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ay3VarArr = (ay3[]) ((Spanned) m).getSpans(0, m.length(), ay3.class)) != null) {
                for (ay3 ay3Var : ay3VarArr) {
                    ay3Var.b = 0.85f;
                }
            }
            yw3Var.setText(m);
            yw3Var.setTextColor(encVar.l);
            int i7 = encVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            yw3Var.setGravity(i);
            int i8 = encVar.p;
            if (i8 != 1) {
                boolean z = kh6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            yw3Var.setTextAlignment(i2);
            yw3Var.setHorizontallyScrolling(false);
            yw3Var.setImeOptions(268435456);
            yw3Var.setFocusableInTouchMode(true);
            yw3Var.setInputType(yw3Var.getInputType() | 16384);
            setBreakStrategy(yw3Var);
            byte b2 = encVar.b;
            int i9 = -1;
            if (b2 == 0) {
                yw3Var.setFrameColor(encVar.l);
                if (bm.B(encVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                yw3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (bm.B(encVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                yw3Var.setFrameColor(i3);
                yw3Var.setTextColor(encVar.l);
            } else if (b2 == 2) {
                if (bm.B(encVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                yw3Var.setFrameColor(i9);
                yw3Var.setTextColor(encVar.l);
            } else if (b2 == 3) {
                yw3Var.setFrameColor(0);
                yw3Var.setTextColor(encVar.l);
            }
            yw3Var.measure(View.MeasureSpec.makeMeasureSpec(encVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(encVar.r, 1073741824));
            yw3Var.layout(0, 0, encVar.q, encVar.r);
            encVar.G = Bitmap.createBitmap(encVar.q, encVar.r, Bitmap.Config.ARGB_8888);
            yw3Var.draw(new Canvas(encVar.G));
            setupMatrix(encVar);
        }

        private void setupMatrix(enc encVar) {
            fn fnVar;
            Matrix matrix = new Matrix();
            encVar.H = matrix;
            Bitmap bitmap = encVar.G;
            if (bitmap == null && (fnVar = encVar.K) != null) {
                cn cnVar = fnVar.w;
                bitmap = cnVar != null ? cnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (encVar.a != 1 && (encVar.b & 2) != 0) {
                encVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            encVar.H.postScale(encVar.f * this.W, encVar.g * this.H);
            encVar.H.postTranslate(encVar.c * this.W, encVar.d * this.H);
            encVar.H.postRotate((float) (((-encVar.e) / 3.141592653589793d) * 180.0d), ((encVar.f / 2.0f) + encVar.c) * this.W, ((encVar.g / 2.0f) + encVar.d) * this.H);
        }

        public void draw(Canvas canvas, int i) {
            canvas.drawPaint(this.clearPaint);
            canvas.save();
            canvas.clipPath(this.clipPath);
            Bitmap bitmap = this.photo;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            }
            long j = (1000000000 / this.fps) * i;
            int size = this.mediaEntities.size();
            for (int i2 = 0; i2 < size; i2++) {
                enc encVar = this.mediaEntities.get(i2);
                drawEntity(canvas, encVar, encVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(yw3 yw3Var) {
            yw3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
