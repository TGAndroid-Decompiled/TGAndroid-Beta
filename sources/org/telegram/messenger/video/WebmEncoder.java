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
        private final ArrayList<jmc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<jmc> arrayList = new ArrayList<>();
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
                jmc jmcVar = this.mediaEntities.get(i3);
                byte b = jmcVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(jmcVar);
                    }
                } else {
                    initStickerEntity(jmcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(jmc jmcVar, Bitmap bitmap, int i) {
            if (bitmap != null && jmcVar != null) {
                if (jmcVar.s != 0.0f || i != 0) {
                    if (jmcVar.M == null) {
                        jmcVar.M = new Canvas(bitmap);
                    }
                    if (jmcVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * jmcVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        jmcVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        jmcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, jmc jmcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            jmc jmcVar2;
            ym ymVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = jmcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = jmcVar.G;
                if (bitmap2 != null && jmcVar.Y > 0 && jmcVar.Z > 0) {
                    rLottieNative.c((int) jmcVar.E, bitmap2, true);
                    Bitmap bitmap3 = jmcVar.G;
                    if ((jmcVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(jmcVar, bitmap3, i);
                    canvas.drawBitmap(jmcVar.G, jmcVar.H, this.bitmapPaint);
                    float f = jmcVar.E + jmcVar.F;
                    jmcVar.E = f;
                    if (f >= jmcVar.D.a[0]) {
                        jmcVar.E = 0.0f;
                    }
                }
            } else if (jmcVar.K != null) {
                float f2 = jmcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + jmcVar.F;
                jmcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    ymVar = jmcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    ymVar.r(true);
                    i4--;
                }
                vm vmVar = ymVar.w;
                if (vmVar != null) {
                    bitmap = vmVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, jmcVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(jmcVar.G, jmcVar.H, this.bitmapPaint);
                ArrayList arrayList = jmcVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < jmcVar.k.size()) {
                        imc imcVar = (imc) jmcVar.k.get(i2);
                        if (imcVar == null || (jmcVar2 = imcVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, jmcVar2, jmcVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(jmc jmcVar) {
            float f;
            int i = (int) (jmcVar.f * this.W);
            jmcVar.Y = i;
            int i2 = (int) (jmcVar.g * this.H);
            jmcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                jmcVar.Z = i2;
                jmcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                jmcVar.Y = i;
                jmcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = jmcVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    jmcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(jmcVar.j, null, null, null, 0, null);
                    jmcVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    jmcVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                jmcVar.L = false;
                ym ymVar = new ym(new File(jmcVar.j), true, 0L, 0, null, null, null, 0L, uic.t0, true, 512, 512, null, 0, true);
                jmcVar.K = ymVar;
                jmcVar.F = ymVar.d[5] / this.fps;
                jmcVar.E = 1.0f;
                ymVar.r(true);
            } else {
                String str = jmcVar.j;
                if (!TextUtils.isEmpty(jmcVar.t) && (jmcVar.b & 16) != 0) {
                    str = jmcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (jmcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                jmcVar.G = decodeFile;
                if (jmcVar.a == 2 && decodeFile != null) {
                    jmcVar.s = ul.M(12.0f) / Math.min(jmcVar.q, jmcVar.r);
                    Pair O0 = ul.O0(jmcVar.j);
                    jmcVar.e = (float) (jmcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = jmcVar.c;
                        float f3 = jmcVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = jmcVar.d;
                        float f6 = jmcVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        jmcVar.f = f11;
                        jmcVar.g = f10;
                        jmcVar.c = f4 - (f11 / 2.0f);
                        jmcVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(jmcVar, jmcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / jmcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = jmcVar.g;
                        float f13 = f12 / width;
                        jmcVar.d = iq1.y(f12, f13, 2.0f, jmcVar.d);
                        jmcVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = jmcVar.f;
                        float f15 = width * f14;
                        jmcVar.c = iq1.y(f14, f15, 2.0f, jmcVar.c);
                        jmcVar.f = f15;
                    }
                }
            }
            setupMatrix(jmcVar);
        }

        private void initTextEntity(final jmc jmcVar) {
            int i;
            int i2;
            int i3;
            vx3[] vx3VarArr;
            Typeface b;
            final uw3 uw3Var = new uw3(org.telegram.messenger.a.b);
            uw3Var.getPaint().setAntiAlias(true);
            uw3Var.H = false;
            uw3Var.setBackgroundColor(0);
            uw3Var.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
            i28 i28Var = jmcVar.n;
            if (i28Var != null && (b = i28Var.b()) != null) {
                uw3Var.setTypeface(b);
            }
            uw3Var.setTextSize(0, jmcVar.m);
            SpannableString spannableString = new SpannableString(jmcVar.j);
            ArrayList arrayList = jmcVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final imc imcVar = (imc) arrayList.get(i4);
                if (imcVar.a != null) {
                    jmc jmcVar2 = new jmc();
                    imcVar.b = jmcVar2;
                    jmcVar2.j = imcVar.a;
                    jmcVar2.b = imcVar.c;
                    um umVar = new um(0L, 1.0f, uw3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            jmc jmcVar3 = jmcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (uw3Var.getPaddingLeft() + f)) / jmcVar3.q) * jmcVar3.f) + jmcVar.c;
                            float f2 = jmcVar3.d;
                            jmc jmcVar4 = jmcVar;
                            float f3 = jmcVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (uw3Var.getPaddingTop() + i8)) / jmcVar4.r) * f3) + f2;
                            if (jmcVar4.e != 0.0f) {
                                float f4 = (jmcVar4.f / 2.0f) + jmcVar4.c;
                                float f5 = (f3 / 2.0f) + jmcVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-jmcVar.e) * d) - (Math.sin(-jmcVar.e) * d2))) + f4;
                                paddingTop = (((float) er8.d(-jmcVar.e, d2, Math.sin(-jmcVar.e) * d)) * f6) + f5;
                            }
                            jmc jmcVar5 = imcVar.b;
                            float f7 = this.measuredSize;
                            jmc jmcVar6 = jmcVar;
                            float f8 = (f7 / jmcVar6.q) * jmcVar6.f;
                            jmcVar5.f = f8;
                            float f9 = (f7 / jmcVar6.r) * jmcVar6.g;
                            jmcVar5.g = f9;
                            jmcVar5.c = paddingLeft - (f8 / 2.0f);
                            jmcVar5.d = paddingTop - (f9 / 2.0f);
                            jmcVar5.e = jmcVar6.e;
                            if (jmcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(jmcVar5);
                            }
                        }
                    };
                    int i6 = imcVar.offset;
                    spannableString.setSpan(umVar, i6, imcVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = yx3.m(spannableString, uw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (vx3VarArr = (vx3[]) ((Spanned) m).getSpans(0, m.length(), vx3.class)) != null) {
                for (vx3 vx3Var : vx3VarArr) {
                    vx3Var.b = 0.85f;
                }
            }
            uw3Var.setText(m);
            uw3Var.setTextColor(jmcVar.l);
            int i7 = jmcVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            uw3Var.setGravity(i);
            int i8 = jmcVar.p;
            if (i8 != 1) {
                boolean z = fg6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            uw3Var.setTextAlignment(i2);
            uw3Var.setHorizontallyScrolling(false);
            uw3Var.setImeOptions(268435456);
            uw3Var.setFocusableInTouchMode(true);
            uw3Var.setInputType(uw3Var.getInputType() | 16384);
            setBreakStrategy(uw3Var);
            byte b2 = jmcVar.b;
            int i9 = -1;
            if (b2 == 0) {
                uw3Var.setFrameColor(jmcVar.l);
                if (ul.B(jmcVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                uw3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (ul.B(jmcVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                uw3Var.setFrameColor(i3);
                uw3Var.setTextColor(jmcVar.l);
            } else if (b2 == 2) {
                if (ul.B(jmcVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                uw3Var.setFrameColor(i9);
                uw3Var.setTextColor(jmcVar.l);
            } else if (b2 == 3) {
                uw3Var.setFrameColor(0);
                uw3Var.setTextColor(jmcVar.l);
            }
            uw3Var.measure(View.MeasureSpec.makeMeasureSpec(jmcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(jmcVar.r, 1073741824));
            uw3Var.layout(0, 0, jmcVar.q, jmcVar.r);
            jmcVar.G = Bitmap.createBitmap(jmcVar.q, jmcVar.r, Bitmap.Config.ARGB_8888);
            uw3Var.draw(new Canvas(jmcVar.G));
            setupMatrix(jmcVar);
        }

        private void setupMatrix(jmc jmcVar) {
            ym ymVar;
            Matrix matrix = new Matrix();
            jmcVar.H = matrix;
            Bitmap bitmap = jmcVar.G;
            if (bitmap == null && (ymVar = jmcVar.K) != null) {
                vm vmVar = ymVar.w;
                bitmap = vmVar != null ? vmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (jmcVar.a != 1 && (jmcVar.b & 2) != 0) {
                jmcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            jmcVar.H.postScale(jmcVar.f * this.W, jmcVar.g * this.H);
            jmcVar.H.postTranslate(jmcVar.c * this.W, jmcVar.d * this.H);
            jmcVar.H.postRotate((float) (((-jmcVar.e) / 3.141592653589793d) * 180.0d), ((jmcVar.f / 2.0f) + jmcVar.c) * this.W, ((jmcVar.g / 2.0f) + jmcVar.d) * this.H);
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
                jmc jmcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, jmcVar, jmcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(uw3 uw3Var) {
            uw3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
