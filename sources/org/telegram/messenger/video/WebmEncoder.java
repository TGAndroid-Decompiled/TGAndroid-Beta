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
        private final ArrayList<xoc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<xoc> arrayList = new ArrayList<>();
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
                xoc xocVar = this.mediaEntities.get(i3);
                byte b = xocVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(xocVar);
                    }
                } else {
                    initStickerEntity(xocVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(xoc xocVar, Bitmap bitmap, int i) {
            if (bitmap != null && xocVar != null) {
                if (xocVar.s != 0.0f || i != 0) {
                    if (xocVar.M == null) {
                        xocVar.M = new Canvas(bitmap);
                    }
                    if (xocVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * xocVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        xocVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        xocVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, xoc xocVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            xoc xocVar2;
            fn fnVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = xocVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = xocVar.G;
                if (bitmap2 != null && xocVar.Y > 0 && xocVar.Z > 0) {
                    rLottieNative.c((int) xocVar.E, bitmap2, true);
                    Bitmap bitmap3 = xocVar.G;
                    if ((xocVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(xocVar, bitmap3, i);
                    canvas.drawBitmap(xocVar.G, xocVar.H, this.bitmapPaint);
                    float f = xocVar.E + xocVar.F;
                    xocVar.E = f;
                    if (f >= xocVar.D.a[0]) {
                        xocVar.E = 0.0f;
                    }
                }
            } else if (xocVar.K != null) {
                float f2 = xocVar.E;
                int i3 = (int) f2;
                float f3 = f2 + xocVar.F;
                xocVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    fnVar = xocVar.K;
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
                    canvas.drawBitmap(bitmap, xocVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(xocVar.G, xocVar.H, this.bitmapPaint);
                ArrayList arrayList = xocVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < xocVar.k.size()) {
                        woc wocVar = (woc) xocVar.k.get(i2);
                        if (wocVar == null || (xocVar2 = wocVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, xocVar2, xocVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(xoc xocVar) {
            float f;
            int i = (int) (xocVar.f * this.W);
            xocVar.Y = i;
            int i2 = (int) (xocVar.g * this.H);
            xocVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                xocVar.Z = i2;
                xocVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                xocVar.Y = i;
                xocVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = xocVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    xocVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(xocVar.j, null, null, null, 0, null);
                    xocVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    xocVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                xocVar.L = false;
                fn fnVar = new fn(new File(xocVar.j), true, 0L, 0, null, null, null, 0L, glc.t0, true, 512, 512, null, 0, true);
                xocVar.K = fnVar;
                xocVar.F = fnVar.d[5] / this.fps;
                xocVar.E = 1.0f;
                fnVar.r(true);
            } else {
                String str = xocVar.j;
                if (!TextUtils.isEmpty(xocVar.t) && (xocVar.b & 16) != 0) {
                    str = xocVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (xocVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                xocVar.G = decodeFile;
                if (xocVar.a == 2 && decodeFile != null) {
                    xocVar.s = bm.M(12.0f) / Math.min(xocVar.q, xocVar.r);
                    Pair O0 = bm.O0(xocVar.j);
                    xocVar.e = (float) (xocVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = xocVar.c;
                        float f3 = xocVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = xocVar.d;
                        float f6 = xocVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        xocVar.f = f11;
                        xocVar.g = f10;
                        xocVar.c = f4 - (f11 / 2.0f);
                        xocVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(xocVar, xocVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / xocVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = xocVar.g;
                        float f13 = f12 / width;
                        xocVar.d = ds1.y(f12, f13, 2.0f, xocVar.d);
                        xocVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = xocVar.f;
                        float f15 = width * f14;
                        xocVar.c = ds1.y(f14, f15, 2.0f, xocVar.c);
                        xocVar.f = f15;
                    }
                }
            }
            setupMatrix(xocVar);
        }

        private void initTextEntity(final xoc xocVar) {
            int i;
            int i2;
            int i3;
            oy3[] oy3VarArr;
            Typeface b;
            final nx3 nx3Var = new nx3(org.telegram.messenger.a.b);
            nx3Var.getPaint().setAntiAlias(true);
            nx3Var.H = false;
            nx3Var.setBackgroundColor(0);
            nx3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            k48 k48Var = xocVar.n;
            if (k48Var != null && (b = k48Var.b()) != null) {
                nx3Var.setTypeface(b);
            }
            nx3Var.setTextSize(0, xocVar.m);
            SpannableString spannableString = new SpannableString(xocVar.j);
            ArrayList arrayList = xocVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final woc wocVar = (woc) arrayList.get(i4);
                if (wocVar.a != null) {
                    xoc xocVar2 = new xoc();
                    wocVar.b = xocVar2;
                    xocVar2.j = wocVar.a;
                    xocVar2.b = wocVar.c;
                    bn bnVar = new bn(0L, 1.0f, nx3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            xoc xocVar3 = xocVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (nx3Var.getPaddingLeft() + f)) / xocVar3.q) * xocVar3.f) + xocVar.c;
                            float f2 = xocVar3.d;
                            xoc xocVar4 = xocVar;
                            float f3 = xocVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (nx3Var.getPaddingTop() + i8)) / xocVar4.r) * f3) + f2;
                            if (xocVar4.e != 0.0f) {
                                float f4 = (xocVar4.f / 2.0f) + xocVar4.c;
                                float f5 = (f3 / 2.0f) + xocVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-xocVar.e) * d) - (Math.sin(-xocVar.e) * d2))) + f4;
                                paddingTop = (((float) dt8.d(-xocVar.e, d2, Math.sin(-xocVar.e) * d)) * f6) + f5;
                            }
                            xoc xocVar5 = wocVar.b;
                            float f7 = this.measuredSize;
                            xoc xocVar6 = xocVar;
                            float f8 = (f7 / xocVar6.q) * xocVar6.f;
                            xocVar5.f = f8;
                            float f9 = (f7 / xocVar6.r) * xocVar6.g;
                            xocVar5.g = f9;
                            xocVar5.c = paddingLeft - (f8 / 2.0f);
                            xocVar5.d = paddingTop - (f9 / 2.0f);
                            xocVar5.e = xocVar6.e;
                            if (xocVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(xocVar5);
                            }
                        }
                    };
                    int i6 = wocVar.offset;
                    spannableString.setSpan(bnVar, i6, wocVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = ry3.m(spannableString, nx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (oy3VarArr = (oy3[]) ((Spanned) m).getSpans(0, m.length(), oy3.class)) != null) {
                for (oy3 oy3Var : oy3VarArr) {
                    oy3Var.b = 0.85f;
                }
            }
            nx3Var.setText(m);
            nx3Var.setTextColor(xocVar.l);
            int i7 = xocVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            nx3Var.setGravity(i);
            int i8 = xocVar.p;
            if (i8 != 1) {
                boolean z = ii6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            nx3Var.setTextAlignment(i2);
            nx3Var.setHorizontallyScrolling(false);
            nx3Var.setImeOptions(268435456);
            nx3Var.setFocusableInTouchMode(true);
            nx3Var.setInputType(nx3Var.getInputType() | 16384);
            setBreakStrategy(nx3Var);
            byte b2 = xocVar.b;
            int i9 = -1;
            if (b2 == 0) {
                nx3Var.setFrameColor(xocVar.l);
                if (bm.B(xocVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                nx3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (bm.B(xocVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                nx3Var.setFrameColor(i3);
                nx3Var.setTextColor(xocVar.l);
            } else if (b2 == 2) {
                if (bm.B(xocVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                nx3Var.setFrameColor(i9);
                nx3Var.setTextColor(xocVar.l);
            } else if (b2 == 3) {
                nx3Var.setFrameColor(0);
                nx3Var.setTextColor(xocVar.l);
            }
            nx3Var.measure(View.MeasureSpec.makeMeasureSpec(xocVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(xocVar.r, 1073741824));
            nx3Var.layout(0, 0, xocVar.q, xocVar.r);
            xocVar.G = Bitmap.createBitmap(xocVar.q, xocVar.r, Bitmap.Config.ARGB_8888);
            nx3Var.draw(new Canvas(xocVar.G));
            setupMatrix(xocVar);
        }

        private void setupMatrix(xoc xocVar) {
            fn fnVar;
            Matrix matrix = new Matrix();
            xocVar.H = matrix;
            Bitmap bitmap = xocVar.G;
            if (bitmap == null && (fnVar = xocVar.K) != null) {
                cn cnVar = fnVar.w;
                bitmap = cnVar != null ? cnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (xocVar.a != 1 && (xocVar.b & 2) != 0) {
                xocVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            xocVar.H.postScale(xocVar.f * this.W, xocVar.g * this.H);
            xocVar.H.postTranslate(xocVar.c * this.W, xocVar.d * this.H);
            xocVar.H.postRotate((float) (((-xocVar.e) / 3.141592653589793d) * 180.0d), ((xocVar.f / 2.0f) + xocVar.c) * this.W, ((xocVar.g / 2.0f) + xocVar.d) * this.H);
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
                xoc xocVar = this.mediaEntities.get(i2);
                drawEntity(canvas, xocVar, xocVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(nx3 nx3Var) {
            nx3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
