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
        private final ArrayList<dsc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<dsc> arrayList = new ArrayList<>();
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
                dsc dscVar = this.mediaEntities.get(i3);
                byte b = dscVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(dscVar);
                    }
                } else {
                    initStickerEntity(dscVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(dsc dscVar, Bitmap bitmap, int i) {
            if (bitmap != null && dscVar != null) {
                if (dscVar.s != 0.0f || i != 0) {
                    if (dscVar.M == null) {
                        dscVar.M = new Canvas(bitmap);
                    }
                    if (dscVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * dscVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        dscVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        dscVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, dsc dscVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            dsc dscVar2;
            fn fnVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = dscVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = dscVar.G;
                if (bitmap2 != null && dscVar.Y > 0 && dscVar.Z > 0) {
                    rLottieNative.c((int) dscVar.E, bitmap2, true);
                    Bitmap bitmap3 = dscVar.G;
                    if ((dscVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(dscVar, bitmap3, i);
                    canvas.drawBitmap(dscVar.G, dscVar.H, this.bitmapPaint);
                    float f = dscVar.E + dscVar.F;
                    dscVar.E = f;
                    if (f >= dscVar.D.a[0]) {
                        dscVar.E = 0.0f;
                    }
                }
            } else if (dscVar.K != null) {
                float f2 = dscVar.E;
                int i3 = (int) f2;
                float f3 = f2 + dscVar.F;
                dscVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    fnVar = dscVar.K;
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
                    canvas.drawBitmap(bitmap, dscVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(dscVar.G, dscVar.H, this.bitmapPaint);
                ArrayList arrayList = dscVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < dscVar.k.size()) {
                        csc cscVar = (csc) dscVar.k.get(i2);
                        if (cscVar == null || (dscVar2 = cscVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, dscVar2, dscVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(dsc dscVar) {
            float f;
            int i = (int) (dscVar.f * this.W);
            dscVar.Y = i;
            int i2 = (int) (dscVar.g * this.H);
            dscVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                dscVar.Z = i2;
                dscVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                dscVar.Y = i;
                dscVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = dscVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    dscVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(dscVar.j, null, null, null, 0, null);
                    dscVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    dscVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                dscVar.L = false;
                fn fnVar = new fn(new File(dscVar.j), true, 0L, 0, null, null, null, 0L, znc.t0, true, 512, 512, null, 0, true);
                dscVar.K = fnVar;
                dscVar.F = fnVar.d[5] / this.fps;
                dscVar.E = 1.0f;
                fnVar.r(true);
            } else {
                String str = dscVar.j;
                if (!TextUtils.isEmpty(dscVar.t) && (dscVar.b & 16) != 0) {
                    str = dscVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (dscVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                dscVar.G = decodeFile;
                if (dscVar.a == 2 && decodeFile != null) {
                    dscVar.s = bm.M(12.0f) / Math.min(dscVar.q, dscVar.r);
                    Pair P0 = bm.P0(dscVar.j);
                    dscVar.e = (float) (dscVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f2 = dscVar.c;
                        float f3 = dscVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = dscVar.d;
                        float f6 = dscVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        dscVar.f = f11;
                        dscVar.g = f10;
                        dscVar.c = f4 - (f11 / 2.0f);
                        dscVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(dscVar, dscVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / dscVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = dscVar.g;
                        float f13 = f12 / width;
                        dscVar.d = xr1.y(f12, f13, 2.0f, dscVar.d);
                        dscVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = dscVar.f;
                        float f15 = width * f14;
                        dscVar.c = xr1.y(f14, f15, 2.0f, dscVar.c);
                        dscVar.f = f15;
                    }
                }
            }
            setupMatrix(dscVar);
        }

        private void initTextEntity(final dsc dscVar) {
            int i;
            int i2;
            int i3;
            py3[] py3VarArr;
            Typeface b;
            final ox3 ox3Var = new ox3(org.telegram.messenger.a.b);
            ox3Var.getPaint().setAntiAlias(true);
            ox3Var.H = false;
            ox3Var.setBackgroundColor(0);
            ox3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            b68 b68Var = dscVar.n;
            if (b68Var != null && (b = b68Var.b()) != null) {
                ox3Var.setTypeface(b);
            }
            ox3Var.setTextSize(0, dscVar.m);
            SpannableString spannableString = new SpannableString(dscVar.j);
            ArrayList arrayList = dscVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final csc cscVar = (csc) arrayList.get(i4);
                if (cscVar.a != null) {
                    dsc dscVar2 = new dsc();
                    cscVar.b = dscVar2;
                    dscVar2.j = cscVar.a;
                    dscVar2.b = cscVar.c;
                    bn bnVar = new bn(0L, 1.0f, ox3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            dsc dscVar3 = dscVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (ox3Var.getPaddingLeft() + f)) / dscVar3.q) * dscVar3.f) + dscVar.c;
                            float f2 = dscVar3.d;
                            dsc dscVar4 = dscVar;
                            float f3 = dscVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (ox3Var.getPaddingTop() + i8)) / dscVar4.r) * f3) + f2;
                            if (dscVar4.e != 0.0f) {
                                float f4 = (dscVar4.f / 2.0f) + dscVar4.c;
                                float f5 = (f3 / 2.0f) + dscVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-dscVar.e) * d) - (Math.sin(-dscVar.e) * d2))) + f4;
                                paddingTop = (((float) vu8.d(-dscVar.e, d2, Math.sin(-dscVar.e) * d)) * f6) + f5;
                            }
                            dsc dscVar5 = cscVar.b;
                            float f7 = this.measuredSize;
                            dsc dscVar6 = dscVar;
                            float f8 = (f7 / dscVar6.q) * dscVar6.f;
                            dscVar5.f = f8;
                            float f9 = (f7 / dscVar6.r) * dscVar6.g;
                            dscVar5.g = f9;
                            dscVar5.c = paddingLeft - (f8 / 2.0f);
                            dscVar5.d = paddingTop - (f9 / 2.0f);
                            dscVar5.e = dscVar6.e;
                            if (dscVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(dscVar5);
                            }
                        }
                    };
                    int i6 = cscVar.offset;
                    spannableString.setSpan(bnVar, i6, cscVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = sy3.m(spannableString, ox3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (py3VarArr = (py3[]) ((Spanned) m).getSpans(0, m.length(), py3.class)) != null) {
                for (py3 py3Var : py3VarArr) {
                    py3Var.b = 0.85f;
                }
            }
            ox3Var.setText(m);
            ox3Var.setTextColor(dscVar.l);
            int i7 = dscVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            ox3Var.setGravity(i);
            int i8 = dscVar.p;
            if (i8 != 1) {
                boolean z = wi6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            ox3Var.setTextAlignment(i2);
            ox3Var.setHorizontallyScrolling(false);
            ox3Var.setImeOptions(268435456);
            ox3Var.setFocusableInTouchMode(true);
            ox3Var.setInputType(ox3Var.getInputType() | 16384);
            setBreakStrategy(ox3Var);
            byte b2 = dscVar.b;
            int i9 = -1;
            if (b2 == 0) {
                ox3Var.setFrameColor(dscVar.l);
                if (bm.B(dscVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                ox3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (bm.B(dscVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                ox3Var.setFrameColor(i3);
                ox3Var.setTextColor(dscVar.l);
            } else if (b2 == 2) {
                if (bm.B(dscVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                ox3Var.setFrameColor(i9);
                ox3Var.setTextColor(dscVar.l);
            } else if (b2 == 3) {
                ox3Var.setFrameColor(0);
                ox3Var.setTextColor(dscVar.l);
            }
            ox3Var.measure(View.MeasureSpec.makeMeasureSpec(dscVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(dscVar.r, 1073741824));
            ox3Var.layout(0, 0, dscVar.q, dscVar.r);
            dscVar.G = Bitmap.createBitmap(dscVar.q, dscVar.r, Bitmap.Config.ARGB_8888);
            ox3Var.draw(new Canvas(dscVar.G));
            setupMatrix(dscVar);
        }

        private void setupMatrix(dsc dscVar) {
            fn fnVar;
            Matrix matrix = new Matrix();
            dscVar.H = matrix;
            Bitmap bitmap = dscVar.G;
            if (bitmap == null && (fnVar = dscVar.K) != null) {
                cn cnVar = fnVar.w;
                bitmap = cnVar != null ? cnVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (dscVar.a != 1 && (dscVar.b & 2) != 0) {
                dscVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            dscVar.H.postScale(dscVar.f * this.W, dscVar.g * this.H);
            dscVar.H.postTranslate(dscVar.c * this.W, dscVar.d * this.H);
            dscVar.H.postRotate((float) (((-dscVar.e) / 3.141592653589793d) * 180.0d), ((dscVar.f / 2.0f) + dscVar.c) * this.W, ((dscVar.g / 2.0f) + dscVar.d) * this.H);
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
                dsc dscVar = this.mediaEntities.get(i2);
                drawEntity(canvas, dscVar, dscVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(ox3 ox3Var) {
            ox3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
