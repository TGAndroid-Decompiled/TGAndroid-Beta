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
        private final ArrayList<umc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<umc> arrayList = new ArrayList<>();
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
                umc umcVar = this.mediaEntities.get(i3);
                byte b = umcVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(umcVar);
                    }
                } else {
                    initStickerEntity(umcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(umc umcVar, Bitmap bitmap, int i) {
            if (bitmap != null && umcVar != null) {
                if (umcVar.s != 0.0f || i != 0) {
                    if (umcVar.M == null) {
                        umcVar.M = new Canvas(bitmap);
                    }
                    if (umcVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * umcVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        umcVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        umcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, umc umcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            umc umcVar2;
            en enVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = umcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = umcVar.G;
                if (bitmap2 != null && umcVar.Y > 0 && umcVar.Z > 0) {
                    rLottieNative.c((int) umcVar.E, bitmap2, true);
                    Bitmap bitmap3 = umcVar.G;
                    if ((umcVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(umcVar, bitmap3, i);
                    canvas.drawBitmap(umcVar.G, umcVar.H, this.bitmapPaint);
                    float f = umcVar.E + umcVar.F;
                    umcVar.E = f;
                    if (f >= umcVar.D.a[0]) {
                        umcVar.E = 0.0f;
                    }
                }
            } else if (umcVar.K != null) {
                float f2 = umcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + umcVar.F;
                umcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    enVar = umcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    enVar.r(true);
                    i4--;
                }
                bn bnVar = enVar.w;
                if (bnVar != null) {
                    bitmap = bnVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, umcVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(umcVar.G, umcVar.H, this.bitmapPaint);
                ArrayList arrayList = umcVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < umcVar.k.size()) {
                        tmc tmcVar = (tmc) umcVar.k.get(i2);
                        if (tmcVar == null || (umcVar2 = tmcVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, umcVar2, umcVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(umc umcVar) {
            float f;
            int i = (int) (umcVar.f * this.W);
            umcVar.Y = i;
            int i2 = (int) (umcVar.g * this.H);
            umcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                umcVar.Z = i2;
                umcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                umcVar.Y = i;
                umcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = umcVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    umcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(umcVar.j, null, null, null, 0, null);
                    umcVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    umcVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                umcVar.L = false;
                en enVar = new en(new File(umcVar.j), true, 0L, 0, null, null, null, 0L, djc.t0, true, 512, 512, null, 0, true);
                umcVar.K = enVar;
                umcVar.F = enVar.d[5] / this.fps;
                umcVar.E = 1.0f;
                enVar.r(true);
            } else {
                String str = umcVar.j;
                if (!TextUtils.isEmpty(umcVar.t) && (umcVar.b & 16) != 0) {
                    str = umcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (umcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                umcVar.G = decodeFile;
                if (umcVar.a == 2 && decodeFile != null) {
                    umcVar.s = am.M(12.0f) / Math.min(umcVar.q, umcVar.r);
                    Pair O0 = am.O0(umcVar.j);
                    umcVar.e = (float) (umcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = umcVar.c;
                        float f3 = umcVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = umcVar.d;
                        float f6 = umcVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        umcVar.f = f11;
                        umcVar.g = f10;
                        umcVar.c = f4 - (f11 / 2.0f);
                        umcVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(umcVar, umcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / umcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = umcVar.g;
                        float f13 = f12 / width;
                        umcVar.d = kq1.y(f12, f13, 2.0f, umcVar.d);
                        umcVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = umcVar.f;
                        float f15 = width * f14;
                        umcVar.c = kq1.y(f14, f15, 2.0f, umcVar.c);
                        umcVar.f = f15;
                    }
                }
            }
            setupMatrix(umcVar);
        }

        private void initTextEntity(final umc umcVar) {
            int i;
            int i2;
            int i3;
            xx3[] xx3VarArr;
            Typeface b;
            final ww3 ww3Var = new ww3(org.telegram.messenger.a.b);
            ww3Var.getPaint().setAntiAlias(true);
            ww3Var.H = false;
            ww3Var.setBackgroundColor(0);
            ww3Var.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
            c38 c38Var = umcVar.n;
            if (c38Var != null && (b = c38Var.b()) != null) {
                ww3Var.setTypeface(b);
            }
            ww3Var.setTextSize(0, umcVar.m);
            SpannableString spannableString = new SpannableString(umcVar.j);
            ArrayList arrayList = umcVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final tmc tmcVar = (tmc) arrayList.get(i4);
                if (tmcVar.a != null) {
                    umc umcVar2 = new umc();
                    tmcVar.b = umcVar2;
                    umcVar2.j = tmcVar.a;
                    umcVar2.b = tmcVar.c;
                    an anVar = new an(0L, 1.0f, ww3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            umc umcVar3 = umcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (ww3Var.getPaddingLeft() + f)) / umcVar3.q) * umcVar3.f) + umcVar.c;
                            float f2 = umcVar3.d;
                            umc umcVar4 = umcVar;
                            float f3 = umcVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (ww3Var.getPaddingTop() + i8)) / umcVar4.r) * f3) + f2;
                            if (umcVar4.e != 0.0f) {
                                float f4 = (umcVar4.f / 2.0f) + umcVar4.c;
                                float f5 = (f3 / 2.0f) + umcVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-umcVar.e) * d) - (Math.sin(-umcVar.e) * d2))) + f4;
                                paddingTop = (((float) zr8.d(-umcVar.e, d2, Math.sin(-umcVar.e) * d)) * f6) + f5;
                            }
                            umc umcVar5 = tmcVar.b;
                            float f7 = this.measuredSize;
                            umc umcVar6 = umcVar;
                            float f8 = (f7 / umcVar6.q) * umcVar6.f;
                            umcVar5.f = f8;
                            float f9 = (f7 / umcVar6.r) * umcVar6.g;
                            umcVar5.g = f9;
                            umcVar5.c = paddingLeft - (f8 / 2.0f);
                            umcVar5.d = paddingTop - (f9 / 2.0f);
                            umcVar5.e = umcVar6.e;
                            if (umcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(umcVar5);
                            }
                        }
                    };
                    int i6 = tmcVar.offset;
                    spannableString.setSpan(anVar, i6, tmcVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = ay3.m(spannableString, ww3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (xx3VarArr = (xx3[]) ((Spanned) m).getSpans(0, m.length(), xx3.class)) != null) {
                for (xx3 xx3Var : xx3VarArr) {
                    xx3Var.b = 0.85f;
                }
            }
            ww3Var.setText(m);
            ww3Var.setTextColor(umcVar.l);
            int i7 = umcVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            ww3Var.setGravity(i);
            int i8 = umcVar.p;
            if (i8 != 1) {
                boolean z = jh6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            ww3Var.setTextAlignment(i2);
            ww3Var.setHorizontallyScrolling(false);
            ww3Var.setImeOptions(268435456);
            ww3Var.setFocusableInTouchMode(true);
            ww3Var.setInputType(ww3Var.getInputType() | 16384);
            setBreakStrategy(ww3Var);
            byte b2 = umcVar.b;
            int i9 = -1;
            if (b2 == 0) {
                ww3Var.setFrameColor(umcVar.l);
                if (am.B(umcVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                ww3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (am.B(umcVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                ww3Var.setFrameColor(i3);
                ww3Var.setTextColor(umcVar.l);
            } else if (b2 == 2) {
                if (am.B(umcVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                ww3Var.setFrameColor(i9);
                ww3Var.setTextColor(umcVar.l);
            } else if (b2 == 3) {
                ww3Var.setFrameColor(0);
                ww3Var.setTextColor(umcVar.l);
            }
            ww3Var.measure(View.MeasureSpec.makeMeasureSpec(umcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(umcVar.r, 1073741824));
            ww3Var.layout(0, 0, umcVar.q, umcVar.r);
            umcVar.G = Bitmap.createBitmap(umcVar.q, umcVar.r, Bitmap.Config.ARGB_8888);
            ww3Var.draw(new Canvas(umcVar.G));
            setupMatrix(umcVar);
        }

        private void setupMatrix(umc umcVar) {
            en enVar;
            Matrix matrix = new Matrix();
            umcVar.H = matrix;
            Bitmap bitmap = umcVar.G;
            if (bitmap == null && (enVar = umcVar.K) != null) {
                bn bnVar = enVar.w;
                bitmap = bnVar != null ? bnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (umcVar.a != 1 && (umcVar.b & 2) != 0) {
                umcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            umcVar.H.postScale(umcVar.f * this.W, umcVar.g * this.H);
            umcVar.H.postTranslate(umcVar.c * this.W, umcVar.d * this.H);
            umcVar.H.postRotate((float) (((-umcVar.e) / 3.141592653589793d) * 180.0d), ((umcVar.f / 2.0f) + umcVar.c) * this.W, ((umcVar.g / 2.0f) + umcVar.d) * this.H);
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
                umc umcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, umcVar, umcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(ww3 ww3Var) {
            ww3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
