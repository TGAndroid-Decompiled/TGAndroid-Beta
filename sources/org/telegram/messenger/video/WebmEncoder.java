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
        private final ArrayList<zoc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<zoc> arrayList = new ArrayList<>();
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
                zoc zocVar = this.mediaEntities.get(i3);
                byte b = zocVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(zocVar);
                    }
                } else {
                    initStickerEntity(zocVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(zoc zocVar, Bitmap bitmap, int i) {
            if (bitmap != null && zocVar != null) {
                if (zocVar.s != 0.0f || i != 0) {
                    if (zocVar.M == null) {
                        zocVar.M = new Canvas(bitmap);
                    }
                    if (zocVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * zocVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        zocVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        zocVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, zoc zocVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            zoc zocVar2;
            fn fnVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = zocVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = zocVar.G;
                if (bitmap2 != null && zocVar.Y > 0 && zocVar.Z > 0) {
                    rLottieNative.c((int) zocVar.E, bitmap2, true);
                    Bitmap bitmap3 = zocVar.G;
                    if ((zocVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(zocVar, bitmap3, i);
                    canvas.drawBitmap(zocVar.G, zocVar.H, this.bitmapPaint);
                    float f = zocVar.E + zocVar.F;
                    zocVar.E = f;
                    if (f >= zocVar.D.a[0]) {
                        zocVar.E = 0.0f;
                    }
                }
            } else if (zocVar.K != null) {
                float f2 = zocVar.E;
                int i3 = (int) f2;
                float f3 = f2 + zocVar.F;
                zocVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    fnVar = zocVar.K;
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
                    canvas.drawBitmap(bitmap, zocVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(zocVar.G, zocVar.H, this.bitmapPaint);
                ArrayList arrayList = zocVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < zocVar.k.size()) {
                        yoc yocVar = (yoc) zocVar.k.get(i2);
                        if (yocVar == null || (zocVar2 = yocVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, zocVar2, zocVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(zoc zocVar) {
            float f;
            int i = (int) (zocVar.f * this.W);
            zocVar.Y = i;
            int i2 = (int) (zocVar.g * this.H);
            zocVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                zocVar.Z = i2;
                zocVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                zocVar.Y = i;
                zocVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = zocVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    zocVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(zocVar.j, null, null, null, 0, null);
                    zocVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    zocVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                zocVar.L = false;
                fn fnVar = new fn(new File(zocVar.j), true, 0L, 0, null, null, null, 0L, ilc.t0, true, 512, 512, null, 0, true);
                zocVar.K = fnVar;
                zocVar.F = fnVar.d[5] / this.fps;
                zocVar.E = 1.0f;
                fnVar.r(true);
            } else {
                String str = zocVar.j;
                if (!TextUtils.isEmpty(zocVar.t) && (zocVar.b & 16) != 0) {
                    str = zocVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (zocVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                zocVar.G = decodeFile;
                if (zocVar.a == 2 && decodeFile != null) {
                    zocVar.s = bm.M(12.0f) / Math.min(zocVar.q, zocVar.r);
                    Pair O0 = bm.O0(zocVar.j);
                    zocVar.e = (float) (zocVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = zocVar.c;
                        float f3 = zocVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = zocVar.d;
                        float f6 = zocVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        zocVar.f = f11;
                        zocVar.g = f10;
                        zocVar.c = f4 - (f11 / 2.0f);
                        zocVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(zocVar, zocVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / zocVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = zocVar.g;
                        float f13 = f12 / width;
                        zocVar.d = ds1.y(f12, f13, 2.0f, zocVar.d);
                        zocVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = zocVar.f;
                        float f15 = width * f14;
                        zocVar.c = ds1.y(f14, f15, 2.0f, zocVar.c);
                        zocVar.f = f15;
                    }
                }
            }
            setupMatrix(zocVar);
        }

        private void initTextEntity(final zoc zocVar) {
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
            m48 m48Var = zocVar.n;
            if (m48Var != null && (b = m48Var.b()) != null) {
                nx3Var.setTypeface(b);
            }
            nx3Var.setTextSize(0, zocVar.m);
            SpannableString spannableString = new SpannableString(zocVar.j);
            ArrayList arrayList = zocVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final yoc yocVar = (yoc) arrayList.get(i4);
                if (yocVar.a != null) {
                    zoc zocVar2 = new zoc();
                    yocVar.b = zocVar2;
                    zocVar2.j = yocVar.a;
                    zocVar2.b = yocVar.c;
                    bn bnVar = new bn(0L, 1.0f, nx3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            zoc zocVar3 = zocVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (nx3Var.getPaddingLeft() + f)) / zocVar3.q) * zocVar3.f) + zocVar.c;
                            float f2 = zocVar3.d;
                            zoc zocVar4 = zocVar;
                            float f3 = zocVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (nx3Var.getPaddingTop() + i8)) / zocVar4.r) * f3) + f2;
                            if (zocVar4.e != 0.0f) {
                                float f4 = (zocVar4.f / 2.0f) + zocVar4.c;
                                float f5 = (f3 / 2.0f) + zocVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-zocVar.e) * d) - (Math.sin(-zocVar.e) * d2))) + f4;
                                paddingTop = (((float) ft8.d(-zocVar.e, d2, Math.sin(-zocVar.e) * d)) * f6) + f5;
                            }
                            zoc zocVar5 = yocVar.b;
                            float f7 = this.measuredSize;
                            zoc zocVar6 = zocVar;
                            float f8 = (f7 / zocVar6.q) * zocVar6.f;
                            zocVar5.f = f8;
                            float f9 = (f7 / zocVar6.r) * zocVar6.g;
                            zocVar5.g = f9;
                            zocVar5.c = paddingLeft - (f8 / 2.0f);
                            zocVar5.d = paddingTop - (f9 / 2.0f);
                            zocVar5.e = zocVar6.e;
                            if (zocVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(zocVar5);
                            }
                        }
                    };
                    int i6 = yocVar.offset;
                    spannableString.setSpan(bnVar, i6, yocVar.length + i6, 33);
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
            nx3Var.setTextColor(zocVar.l);
            int i7 = zocVar.p;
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
            int i8 = zocVar.p;
            if (i8 != 1) {
                boolean z = ki6.a0;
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
            byte b2 = zocVar.b;
            int i9 = -1;
            if (b2 == 0) {
                nx3Var.setFrameColor(zocVar.l);
                if (bm.B(zocVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                nx3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (bm.B(zocVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                nx3Var.setFrameColor(i3);
                nx3Var.setTextColor(zocVar.l);
            } else if (b2 == 2) {
                if (bm.B(zocVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                nx3Var.setFrameColor(i9);
                nx3Var.setTextColor(zocVar.l);
            } else if (b2 == 3) {
                nx3Var.setFrameColor(0);
                nx3Var.setTextColor(zocVar.l);
            }
            nx3Var.measure(View.MeasureSpec.makeMeasureSpec(zocVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(zocVar.r, 1073741824));
            nx3Var.layout(0, 0, zocVar.q, zocVar.r);
            zocVar.G = Bitmap.createBitmap(zocVar.q, zocVar.r, Bitmap.Config.ARGB_8888);
            nx3Var.draw(new Canvas(zocVar.G));
            setupMatrix(zocVar);
        }

        private void setupMatrix(zoc zocVar) {
            fn fnVar;
            Matrix matrix = new Matrix();
            zocVar.H = matrix;
            Bitmap bitmap = zocVar.G;
            if (bitmap == null && (fnVar = zocVar.K) != null) {
                cn cnVar = fnVar.w;
                bitmap = cnVar != null ? cnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (zocVar.a != 1 && (zocVar.b & 2) != 0) {
                zocVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            zocVar.H.postScale(zocVar.f * this.W, zocVar.g * this.H);
            zocVar.H.postTranslate(zocVar.c * this.W, zocVar.d * this.H);
            zocVar.H.postRotate((float) (((-zocVar.e) / 3.141592653589793d) * 180.0d), ((zocVar.f / 2.0f) + zocVar.c) * this.W, ((zocVar.g / 2.0f) + zocVar.d) * this.H);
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
                zoc zocVar = this.mediaEntities.get(i2);
                drawEntity(canvas, zocVar, zocVar.l, j);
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
