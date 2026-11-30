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
        private final ArrayList<lic> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<lic> arrayList = new ArrayList<>();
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
                lic licVar = this.mediaEntities.get(i3);
                byte b = licVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(licVar);
                    }
                } else {
                    initStickerEntity(licVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(lic licVar, Bitmap bitmap, int i) {
            if (bitmap != null && licVar != null) {
                if (licVar.s != 0.0f || i != 0) {
                    if (licVar.M == null) {
                        licVar.M = new Canvas(bitmap);
                    }
                    if (licVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * licVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        licVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        licVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, lic licVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            lic licVar2;
            lm lmVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = licVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = licVar.G;
                if (bitmap2 != null && licVar.Y > 0 && licVar.Z > 0) {
                    rLottieNative.c((int) licVar.E, bitmap2, true);
                    Bitmap bitmap3 = licVar.G;
                    if ((licVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(licVar, bitmap3, i);
                    canvas.drawBitmap(licVar.G, licVar.H, this.bitmapPaint);
                    float f = licVar.E + licVar.F;
                    licVar.E = f;
                    if (f >= licVar.D.a[0]) {
                        licVar.E = 0.0f;
                    }
                }
            } else if (licVar.K != null) {
                float f2 = licVar.E;
                int i3 = (int) f2;
                float f3 = f2 + licVar.F;
                licVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    lmVar = licVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    lmVar.r(true);
                    i4--;
                }
                im imVar = lmVar.w;
                if (imVar != null) {
                    bitmap = imVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, licVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(licVar.G, licVar.H, this.bitmapPaint);
                ArrayList arrayList = licVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < licVar.k.size()) {
                        kic kicVar = (kic) licVar.k.get(i2);
                        if (kicVar == null || (licVar2 = kicVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, licVar2, licVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(lic licVar) {
            float f;
            int i = (int) (licVar.f * this.W);
            licVar.Y = i;
            int i2 = (int) (licVar.g * this.H);
            licVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                licVar.Z = i2;
                licVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                licVar.Y = i;
                licVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = licVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    licVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(licVar.j, null, null, null, 0, null);
                    licVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    licVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                licVar.L = false;
                lm lmVar = new lm(new File(licVar.j), true, 0L, 0, null, null, null, 0L, wec.t0, true, 512, 512, null, 0, true);
                licVar.K = lmVar;
                licVar.F = lmVar.d[5] / this.fps;
                licVar.E = 1.0f;
                lmVar.r(true);
            } else {
                String str = licVar.j;
                if (!TextUtils.isEmpty(licVar.t) && (licVar.b & 16) != 0) {
                    str = licVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (licVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                licVar.G = decodeFile;
                if (licVar.a == 2 && decodeFile != null) {
                    licVar.s = hl.M(12.0f) / Math.min(licVar.q, licVar.r);
                    Pair O0 = hl.O0(licVar.j);
                    licVar.e = (float) (licVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = licVar.c;
                        float f3 = licVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = licVar.d;
                        float f6 = licVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        licVar.f = f11;
                        licVar.g = f10;
                        licVar.c = f4 - (f11 / 2.0f);
                        licVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(licVar, licVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / licVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = licVar.g;
                        float f13 = f12 / width;
                        licVar.d = dp1.z(f12, f13, 2.0f, licVar.d);
                        licVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = licVar.f;
                        float f15 = width * f14;
                        licVar.c = dp1.z(f14, f15, 2.0f, licVar.c);
                        licVar.f = f15;
                    }
                }
            }
            setupMatrix(licVar);
        }

        private void initTextEntity(final lic licVar) {
            int i;
            int i2;
            int i3;
            yv3[] yv3VarArr;
            Typeface b;
            final wu3 wu3Var = new wu3(org.telegram.messenger.a.b);
            wu3Var.getPaint().setAntiAlias(true);
            wu3Var.H = false;
            wu3Var.setBackgroundColor(0);
            wu3Var.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
            zy7 zy7Var = licVar.n;
            if (zy7Var != null && (b = zy7Var.b()) != null) {
                wu3Var.setTypeface(b);
            }
            wu3Var.setTextSize(0, licVar.m);
            SpannableString spannableString = new SpannableString(licVar.j);
            ArrayList arrayList = licVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final kic kicVar = (kic) arrayList.get(i4);
                if (kicVar.a != null) {
                    lic licVar2 = new lic();
                    kicVar.b = licVar2;
                    licVar2.j = kicVar.a;
                    licVar2.b = kicVar.c;
                    hm hmVar = new hm(0L, 1.0f, wu3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            lic licVar3 = licVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (wu3Var.getPaddingLeft() + f)) / licVar3.q) * licVar3.f) + licVar.c;
                            float f2 = licVar3.d;
                            lic licVar4 = licVar;
                            float f3 = licVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (wu3Var.getPaddingTop() + i8)) / licVar4.r) * f3) + f2;
                            if (licVar4.e != 0.0f) {
                                float f4 = (licVar4.f / 2.0f) + licVar4.c;
                                float f5 = (f3 / 2.0f) + licVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-licVar.e) * d) - (Math.sin(-licVar.e) * d2))) + f4;
                                paddingTop = (((float) tn8.d(-licVar.e, d2, Math.sin(-licVar.e) * d)) * f6) + f5;
                            }
                            lic licVar5 = kicVar.b;
                            float f7 = this.measuredSize;
                            lic licVar6 = licVar;
                            float f8 = (f7 / licVar6.q) * licVar6.f;
                            licVar5.f = f8;
                            float f9 = (f7 / licVar6.r) * licVar6.g;
                            licVar5.g = f9;
                            licVar5.c = paddingLeft - (f8 / 2.0f);
                            licVar5.d = paddingTop - (f9 / 2.0f);
                            licVar5.e = licVar6.e;
                            if (licVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(licVar5);
                            }
                        }
                    };
                    int i6 = kicVar.offset;
                    spannableString.setSpan(hmVar, i6, kicVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = bw3.m(spannableString, wu3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (yv3VarArr = (yv3[]) ((Spanned) m).getSpans(0, m.length(), yv3.class)) != null) {
                for (yv3 yv3Var : yv3VarArr) {
                    yv3Var.b = 0.85f;
                }
            }
            wu3Var.setText(m);
            wu3Var.setTextColor(licVar.l);
            int i7 = licVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            wu3Var.setGravity(i);
            int i8 = licVar.p;
            if (i8 != 1) {
                boolean z = xd6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            wu3Var.setTextAlignment(i2);
            wu3Var.setHorizontallyScrolling(false);
            wu3Var.setImeOptions(268435456);
            wu3Var.setFocusableInTouchMode(true);
            wu3Var.setInputType(wu3Var.getInputType() | 16384);
            setBreakStrategy(wu3Var);
            byte b2 = licVar.b;
            int i9 = -1;
            if (b2 == 0) {
                wu3Var.setFrameColor(licVar.l);
                if (hl.B(licVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                wu3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (hl.B(licVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                wu3Var.setFrameColor(i3);
                wu3Var.setTextColor(licVar.l);
            } else if (b2 == 2) {
                if (hl.B(licVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                wu3Var.setFrameColor(i9);
                wu3Var.setTextColor(licVar.l);
            } else if (b2 == 3) {
                wu3Var.setFrameColor(0);
                wu3Var.setTextColor(licVar.l);
            }
            wu3Var.measure(View.MeasureSpec.makeMeasureSpec(licVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(licVar.r, 1073741824));
            wu3Var.layout(0, 0, licVar.q, licVar.r);
            licVar.G = Bitmap.createBitmap(licVar.q, licVar.r, Bitmap.Config.ARGB_8888);
            wu3Var.draw(new Canvas(licVar.G));
            setupMatrix(licVar);
        }

        private void setupMatrix(lic licVar) {
            lm lmVar;
            Matrix matrix = new Matrix();
            licVar.H = matrix;
            Bitmap bitmap = licVar.G;
            if (bitmap == null && (lmVar = licVar.K) != null) {
                im imVar = lmVar.w;
                bitmap = imVar != null ? imVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (licVar.a != 1 && (licVar.b & 2) != 0) {
                licVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            licVar.H.postScale(licVar.f * this.W, licVar.g * this.H);
            licVar.H.postTranslate(licVar.c * this.W, licVar.d * this.H);
            licVar.H.postRotate((float) (((-licVar.e) / 3.141592653589793d) * 180.0d), ((licVar.f / 2.0f) + licVar.c) * this.W, ((licVar.g / 2.0f) + licVar.d) * this.H);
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
                lic licVar = this.mediaEntities.get(i2);
                drawEntity(canvas, licVar, licVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(wu3 wu3Var) {
            wu3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
