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
        private final ArrayList<voc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<voc> arrayList = new ArrayList<>();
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
                voc vocVar = this.mediaEntities.get(i3);
                byte b = vocVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(vocVar);
                    }
                } else {
                    initStickerEntity(vocVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(voc vocVar, Bitmap bitmap, int i) {
            if (bitmap != null && vocVar != null) {
                if (vocVar.s != 0.0f || i != 0) {
                    if (vocVar.M == null) {
                        vocVar.M = new Canvas(bitmap);
                    }
                    if (vocVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * vocVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        vocVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        vocVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, voc vocVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            voc vocVar2;
            fn fnVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = vocVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = vocVar.G;
                if (bitmap2 != null && vocVar.Y > 0 && vocVar.Z > 0) {
                    rLottieNative.c((int) vocVar.E, bitmap2, true);
                    Bitmap bitmap3 = vocVar.G;
                    if ((vocVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(vocVar, bitmap3, i);
                    canvas.drawBitmap(vocVar.G, vocVar.H, this.bitmapPaint);
                    float f = vocVar.E + vocVar.F;
                    vocVar.E = f;
                    if (f >= vocVar.D.a[0]) {
                        vocVar.E = 0.0f;
                    }
                }
            } else if (vocVar.K != null) {
                float f2 = vocVar.E;
                int i3 = (int) f2;
                float f3 = f2 + vocVar.F;
                vocVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    fnVar = vocVar.K;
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
                    canvas.drawBitmap(bitmap, vocVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(vocVar.G, vocVar.H, this.bitmapPaint);
                ArrayList arrayList = vocVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < vocVar.k.size()) {
                        uoc uocVar = (uoc) vocVar.k.get(i2);
                        if (uocVar == null || (vocVar2 = uocVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, vocVar2, vocVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(voc vocVar) {
            float f;
            int i = (int) (vocVar.f * this.W);
            vocVar.Y = i;
            int i2 = (int) (vocVar.g * this.H);
            vocVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                vocVar.Z = i2;
                vocVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                vocVar.Y = i;
                vocVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = vocVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    vocVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(vocVar.j, null, null, null, 0, null);
                    vocVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    vocVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                vocVar.L = false;
                fn fnVar = new fn(new File(vocVar.j), true, 0L, 0, null, null, null, 0L, dlc.t0, true, 512, 512, null, 0, true);
                vocVar.K = fnVar;
                vocVar.F = fnVar.d[5] / this.fps;
                vocVar.E = 1.0f;
                fnVar.r(true);
            } else {
                String str = vocVar.j;
                if (!TextUtils.isEmpty(vocVar.t) && (vocVar.b & 16) != 0) {
                    str = vocVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (vocVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                vocVar.G = decodeFile;
                if (vocVar.a == 2 && decodeFile != null) {
                    vocVar.s = bm.M(12.0f) / Math.min(vocVar.q, vocVar.r);
                    Pair O0 = bm.O0(vocVar.j);
                    vocVar.e = (float) (vocVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = vocVar.c;
                        float f3 = vocVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = vocVar.d;
                        float f6 = vocVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        vocVar.f = f11;
                        vocVar.g = f10;
                        vocVar.c = f4 - (f11 / 2.0f);
                        vocVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(vocVar, vocVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / vocVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = vocVar.g;
                        float f13 = f12 / width;
                        vocVar.d = ds1.y(f12, f13, 2.0f, vocVar.d);
                        vocVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = vocVar.f;
                        float f15 = width * f14;
                        vocVar.c = ds1.y(f14, f15, 2.0f, vocVar.c);
                        vocVar.f = f15;
                    }
                }
            }
            setupMatrix(vocVar);
        }

        private void initTextEntity(final voc vocVar) {
            int i;
            int i2;
            int i3;
            ny3[] ny3VarArr;
            Typeface b;
            final mx3 mx3Var = new mx3(org.telegram.messenger.a.b);
            mx3Var.getPaint().setAntiAlias(true);
            mx3Var.H = false;
            mx3Var.setBackgroundColor(0);
            mx3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            j48 j48Var = vocVar.n;
            if (j48Var != null && (b = j48Var.b()) != null) {
                mx3Var.setTypeface(b);
            }
            mx3Var.setTextSize(0, vocVar.m);
            SpannableString spannableString = new SpannableString(vocVar.j);
            ArrayList arrayList = vocVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final uoc uocVar = (uoc) arrayList.get(i4);
                if (uocVar.a != null) {
                    voc vocVar2 = new voc();
                    uocVar.b = vocVar2;
                    vocVar2.j = uocVar.a;
                    vocVar2.b = uocVar.c;
                    bn bnVar = new bn(0L, 1.0f, mx3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            voc vocVar3 = vocVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (mx3Var.getPaddingLeft() + f)) / vocVar3.q) * vocVar3.f) + vocVar.c;
                            float f2 = vocVar3.d;
                            voc vocVar4 = vocVar;
                            float f3 = vocVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (mx3Var.getPaddingTop() + i8)) / vocVar4.r) * f3) + f2;
                            if (vocVar4.e != 0.0f) {
                                float f4 = (vocVar4.f / 2.0f) + vocVar4.c;
                                float f5 = (f3 / 2.0f) + vocVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-vocVar.e) * d) - (Math.sin(-vocVar.e) * d2))) + f4;
                                paddingTop = (((float) ct8.d(-vocVar.e, d2, Math.sin(-vocVar.e) * d)) * f6) + f5;
                            }
                            voc vocVar5 = uocVar.b;
                            float f7 = this.measuredSize;
                            voc vocVar6 = vocVar;
                            float f8 = (f7 / vocVar6.q) * vocVar6.f;
                            vocVar5.f = f8;
                            float f9 = (f7 / vocVar6.r) * vocVar6.g;
                            vocVar5.g = f9;
                            vocVar5.c = paddingLeft - (f8 / 2.0f);
                            vocVar5.d = paddingTop - (f9 / 2.0f);
                            vocVar5.e = vocVar6.e;
                            if (vocVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(vocVar5);
                            }
                        }
                    };
                    int i6 = uocVar.offset;
                    spannableString.setSpan(bnVar, i6, uocVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = qy3.m(spannableString, mx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ny3VarArr = (ny3[]) ((Spanned) m).getSpans(0, m.length(), ny3.class)) != null) {
                for (ny3 ny3Var : ny3VarArr) {
                    ny3Var.b = 0.85f;
                }
            }
            mx3Var.setText(m);
            mx3Var.setTextColor(vocVar.l);
            int i7 = vocVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            mx3Var.setGravity(i);
            int i8 = vocVar.p;
            if (i8 != 1) {
                boolean z = hi6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            mx3Var.setTextAlignment(i2);
            mx3Var.setHorizontallyScrolling(false);
            mx3Var.setImeOptions(268435456);
            mx3Var.setFocusableInTouchMode(true);
            mx3Var.setInputType(mx3Var.getInputType() | 16384);
            setBreakStrategy(mx3Var);
            byte b2 = vocVar.b;
            int i9 = -1;
            if (b2 == 0) {
                mx3Var.setFrameColor(vocVar.l);
                if (bm.B(vocVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                mx3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (bm.B(vocVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                mx3Var.setFrameColor(i3);
                mx3Var.setTextColor(vocVar.l);
            } else if (b2 == 2) {
                if (bm.B(vocVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                mx3Var.setFrameColor(i9);
                mx3Var.setTextColor(vocVar.l);
            } else if (b2 == 3) {
                mx3Var.setFrameColor(0);
                mx3Var.setTextColor(vocVar.l);
            }
            mx3Var.measure(View.MeasureSpec.makeMeasureSpec(vocVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(vocVar.r, 1073741824));
            mx3Var.layout(0, 0, vocVar.q, vocVar.r);
            vocVar.G = Bitmap.createBitmap(vocVar.q, vocVar.r, Bitmap.Config.ARGB_8888);
            mx3Var.draw(new Canvas(vocVar.G));
            setupMatrix(vocVar);
        }

        private void setupMatrix(voc vocVar) {
            fn fnVar;
            Matrix matrix = new Matrix();
            vocVar.H = matrix;
            Bitmap bitmap = vocVar.G;
            if (bitmap == null && (fnVar = vocVar.K) != null) {
                cn cnVar = fnVar.w;
                bitmap = cnVar != null ? cnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (vocVar.a != 1 && (vocVar.b & 2) != 0) {
                vocVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            vocVar.H.postScale(vocVar.f * this.W, vocVar.g * this.H);
            vocVar.H.postTranslate(vocVar.c * this.W, vocVar.d * this.H);
            vocVar.H.postRotate((float) (((-vocVar.e) / 3.141592653589793d) * 180.0d), ((vocVar.f / 2.0f) + vocVar.c) * this.W, ((vocVar.g / 2.0f) + vocVar.d) * this.H);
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
                voc vocVar = this.mediaEntities.get(i2);
                drawEntity(canvas, vocVar, vocVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(mx3 mx3Var) {
            mx3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
