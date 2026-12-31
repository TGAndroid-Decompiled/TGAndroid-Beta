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
        private final ArrayList<zlf> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<zlf> arrayList = new ArrayList<>();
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
                zlf zlfVar = this.mediaEntities.get(i3);
                byte b = zlfVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(zlfVar);
                    }
                } else {
                    initStickerEntity(zlfVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(zlf zlfVar, Bitmap bitmap, int i) {
            if (bitmap != null && zlfVar != null) {
                if (zlfVar.s != 0.0f || i != 0) {
                    if (zlfVar.M == null) {
                        zlfVar.M = new Canvas(bitmap);
                    }
                    if (zlfVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * zlfVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        zlfVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        zlfVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, zlf zlfVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            zlf zlfVar2;
            tn tnVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = zlfVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = zlfVar.G;
                if (bitmap2 != null && zlfVar.Y > 0 && zlfVar.Z > 0) {
                    rLottieNative.c((int) zlfVar.E, bitmap2, true);
                    Bitmap bitmap3 = zlfVar.G;
                    if ((zlfVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(zlfVar, bitmap3, i);
                    canvas.drawBitmap(zlfVar.G, zlfVar.H, this.bitmapPaint);
                    float f = zlfVar.E + zlfVar.F;
                    zlfVar.E = f;
                    if (f >= zlfVar.D.a[0]) {
                        zlfVar.E = 0.0f;
                    }
                }
            } else if (zlfVar.K != null) {
                float f2 = zlfVar.E;
                int i3 = (int) f2;
                float f3 = f2 + zlfVar.F;
                zlfVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    tnVar = zlfVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    tnVar.r(true);
                    i4--;
                }
                qn qnVar = tnVar.w;
                if (qnVar != null) {
                    bitmap = qnVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, zlfVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(zlfVar.G, zlfVar.H, this.bitmapPaint);
                ArrayList arrayList = zlfVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < zlfVar.k.size()) {
                        ylf ylfVar = (ylf) zlfVar.k.get(i2);
                        if (ylfVar == null || (zlfVar2 = ylfVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, zlfVar2, zlfVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(zlf zlfVar) {
            float f;
            int i = (int) (zlfVar.f * this.W);
            zlfVar.Y = i;
            int i2 = (int) (zlfVar.g * this.H);
            zlfVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                zlfVar.Z = i2;
                zlfVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                zlfVar.Y = i;
                zlfVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = zlfVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    zlfVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(zlfVar.j, null, null, null, 0, null);
                    zlfVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    zlfVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                zlfVar.L = false;
                tn tnVar = new tn(new File(zlfVar.j), true, 0L, 0, null, null, null, 0L, zhf.w0, true, 512, 512, null, 0, true);
                zlfVar.K = tnVar;
                zlfVar.F = tnVar.d[5] / this.fps;
                zlfVar.E = 1.0f;
                tnVar.r(true);
            } else {
                String str = zlfVar.j;
                if (!TextUtils.isEmpty(zlfVar.t) && (zlfVar.b & 16) != 0) {
                    str = zlfVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (zlfVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                zlfVar.G = decodeFile;
                if (zlfVar.a == 2 && decodeFile != null) {
                    zlfVar.s = pm.M(12.0f) / Math.min(zlfVar.q, zlfVar.r);
                    Pair P0 = pm.P0(zlfVar.j);
                    zlfVar.e = (float) (zlfVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f2 = zlfVar.c;
                        float f3 = zlfVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = zlfVar.d;
                        float f6 = zlfVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        zlfVar.f = f11;
                        zlfVar.g = f10;
                        zlfVar.c = f4 - (f11 / 2.0f);
                        zlfVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(zlfVar, zlfVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / zlfVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = zlfVar.g;
                        float f13 = f12 / width;
                        zlfVar.d = vp1.x(f12, f13, 2.0f, zlfVar.d);
                        zlfVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = zlfVar.f;
                        float f15 = width * f14;
                        zlfVar.c = vp1.x(f14, f15, 2.0f, zlfVar.c);
                        zlfVar.f = f15;
                    }
                }
            }
            setupMatrix(zlfVar);
        }

        private void initTextEntity(final zlf zlfVar) {
            int i;
            int i2;
            int i3;
            tx3[] tx3VarArr;
            Typeface b;
            final kw3 kw3Var = new kw3(org.telegram.messenger.a.b);
            kw3Var.getPaint().setAntiAlias(true);
            kw3Var.K = false;
            kw3Var.setBackgroundColor(0);
            kw3Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
            y18 y18Var = zlfVar.n;
            if (y18Var != null && (b = y18Var.b()) != null) {
                kw3Var.setTypeface(b);
            }
            kw3Var.setTextSize(0, zlfVar.m);
            SpannableString spannableString = new SpannableString(zlfVar.j);
            ArrayList arrayList = zlfVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final ylf ylfVar = (ylf) arrayList.get(i4);
                if (ylfVar.a != null) {
                    zlf zlfVar2 = new zlf();
                    ylfVar.b = zlfVar2;
                    zlfVar2.j = ylfVar.a;
                    zlfVar2.b = ylfVar.c;
                    pn pnVar = new pn(0L, 1.0f, kw3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            zlf zlfVar3 = zlfVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (kw3Var.getPaddingLeft() + f)) / zlfVar3.q) * zlfVar3.f) + zlfVar.c;
                            float f2 = zlfVar3.d;
                            zlf zlfVar4 = zlfVar;
                            float f3 = zlfVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (kw3Var.getPaddingTop() + i8)) / zlfVar4.r) * f3) + f2;
                            if (zlfVar4.e != 0.0f) {
                                float f4 = (zlfVar4.f / 2.0f) + zlfVar4.c;
                                float f5 = (f3 / 2.0f) + zlfVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-zlfVar.e) * d) - (Math.sin(-zlfVar.e) * d2))) + f4;
                                paddingTop = (((float) qp8.d(-zlfVar.e, d2, Math.sin(-zlfVar.e) * d)) * f6) + f5;
                            }
                            zlf zlfVar5 = ylfVar.b;
                            float f7 = this.measuredSize;
                            zlf zlfVar6 = zlfVar;
                            float f8 = (f7 / zlfVar6.q) * zlfVar6.f;
                            zlfVar5.f = f8;
                            float f9 = (f7 / zlfVar6.r) * zlfVar6.g;
                            zlfVar5.g = f9;
                            zlfVar5.c = paddingLeft - (f8 / 2.0f);
                            zlfVar5.d = paddingTop - (f9 / 2.0f);
                            zlfVar5.e = zlfVar6.e;
                            if (zlfVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(zlfVar5);
                            }
                        }
                    };
                    int i6 = ylfVar.offset;
                    spannableString.setSpan(pnVar, i6, ylfVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = wx3.m(spannableString, kw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (tx3VarArr = (tx3[]) ((Spanned) m).getSpans(0, m.length(), tx3.class)) != null) {
                for (tx3 tx3Var : tx3VarArr) {
                    tx3Var.b = 0.85f;
                }
            }
            kw3Var.setText(m);
            kw3Var.setTextColor(zlfVar.l);
            int i7 = zlfVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            kw3Var.setGravity(i);
            int i8 = zlfVar.p;
            if (i8 != 1) {
                boolean z = rf6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            kw3Var.setTextAlignment(i2);
            kw3Var.setHorizontallyScrolling(false);
            kw3Var.setImeOptions(268435456);
            kw3Var.setFocusableInTouchMode(true);
            kw3Var.setInputType(kw3Var.getInputType() | 16384);
            setBreakStrategy(kw3Var);
            byte b2 = zlfVar.b;
            int i9 = -1;
            if (b2 == 0) {
                kw3Var.setFrameColor(zlfVar.l);
                if (pm.B(zlfVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                kw3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (pm.B(zlfVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                kw3Var.setFrameColor(i3);
                kw3Var.setTextColor(zlfVar.l);
            } else if (b2 == 2) {
                if (pm.B(zlfVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                kw3Var.setFrameColor(i9);
                kw3Var.setTextColor(zlfVar.l);
            } else if (b2 == 3) {
                kw3Var.setFrameColor(0);
                kw3Var.setTextColor(zlfVar.l);
            }
            kw3Var.measure(View.MeasureSpec.makeMeasureSpec(zlfVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(zlfVar.r, 1073741824));
            kw3Var.layout(0, 0, zlfVar.q, zlfVar.r);
            zlfVar.G = Bitmap.createBitmap(zlfVar.q, zlfVar.r, Bitmap.Config.ARGB_8888);
            kw3Var.draw(new Canvas(zlfVar.G));
            setupMatrix(zlfVar);
        }

        private void setupMatrix(zlf zlfVar) {
            tn tnVar;
            Matrix matrix = new Matrix();
            zlfVar.H = matrix;
            Bitmap bitmap = zlfVar.G;
            if (bitmap == null && (tnVar = zlfVar.K) != null) {
                qn qnVar = tnVar.w;
                bitmap = qnVar != null ? qnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (zlfVar.a != 1 && (zlfVar.b & 2) != 0) {
                zlfVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            zlfVar.H.postScale(zlfVar.f * this.W, zlfVar.g * this.H);
            zlfVar.H.postTranslate(zlfVar.c * this.W, zlfVar.d * this.H);
            zlfVar.H.postRotate((float) (((-zlfVar.e) / 3.141592653589793d) * 180.0d), ((zlfVar.f / 2.0f) + zlfVar.c) * this.W, ((zlfVar.g / 2.0f) + zlfVar.d) * this.H);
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
                zlf zlfVar = this.mediaEntities.get(i2);
                drawEntity(canvas, zlfVar, zlfVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(kw3 kw3Var) {
            kw3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
