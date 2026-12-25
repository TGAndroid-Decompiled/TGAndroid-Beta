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
        private final ArrayList<zyc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<zyc> arrayList = new ArrayList<>();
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
                zyc zycVar = this.mediaEntities.get(i3);
                byte b = zycVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(zycVar);
                    }
                } else {
                    initStickerEntity(zycVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(zyc zycVar, Bitmap bitmap, int i) {
            if (bitmap != null && zycVar != null) {
                if (zycVar.s != 0.0f || i != 0) {
                    if (zycVar.M == null) {
                        zycVar.M = new Canvas(bitmap);
                    }
                    if (zycVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * zycVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        zycVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        zycVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, zyc zycVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            zyc zycVar2;
            ho hoVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = zycVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = zycVar.G;
                if (bitmap2 != null && zycVar.Y > 0 && zycVar.Z > 0) {
                    rLottieNative.c((int) zycVar.E, bitmap2, true);
                    Bitmap bitmap3 = zycVar.G;
                    if ((zycVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(zycVar, bitmap3, i);
                    canvas.drawBitmap(zycVar.G, zycVar.H, this.bitmapPaint);
                    float f = zycVar.E + zycVar.F;
                    zycVar.E = f;
                    if (f >= zycVar.D.a[0]) {
                        zycVar.E = 0.0f;
                    }
                }
            } else if (zycVar.K != null) {
                float f2 = zycVar.E;
                int i3 = (int) f2;
                float f3 = f2 + zycVar.F;
                zycVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    hoVar = zycVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    hoVar.r(true);
                    i4--;
                }
                eo eoVar = hoVar.w;
                if (eoVar != null) {
                    bitmap = eoVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, zycVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(zycVar.G, zycVar.H, this.bitmapPaint);
                ArrayList arrayList = zycVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < zycVar.k.size()) {
                        yyc yycVar = (yyc) zycVar.k.get(i2);
                        if (yycVar == null || (zycVar2 = yycVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, zycVar2, zycVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(zyc zycVar) {
            float f;
            int i = (int) (zycVar.f * this.W);
            zycVar.Y = i;
            int i2 = (int) (zycVar.g * this.H);
            zycVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                zycVar.Z = i2;
                zycVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                zycVar.Y = i;
                zycVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = zycVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    zycVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(zycVar.j, null, null, null, 0, null);
                    zycVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    zycVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                zycVar.L = false;
                ho hoVar = new ho(new File(zycVar.j), true, 0L, 0, null, null, null, 0L, yuc.w0, true, 512, 512, null, 0, true);
                zycVar.K = hoVar;
                zycVar.F = hoVar.d[5] / this.fps;
                zycVar.E = 1.0f;
                hoVar.r(true);
            } else {
                String str = zycVar.j;
                if (!TextUtils.isEmpty(zycVar.t) && (zycVar.b & 16) != 0) {
                    str = zycVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (zycVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                zycVar.G = decodeFile;
                if (zycVar.a == 2 && decodeFile != null) {
                    zycVar.s = cn.M(12.0f) / Math.min(zycVar.q, zycVar.r);
                    Pair P0 = cn.P0(zycVar.j);
                    zycVar.e = (float) (zycVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f2 = zycVar.c;
                        float f3 = zycVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = zycVar.d;
                        float f6 = zycVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        zycVar.f = f11;
                        zycVar.g = f10;
                        zycVar.c = f4 - (f11 / 2.0f);
                        zycVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(zycVar, zycVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / zycVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = zycVar.g;
                        float f13 = f12 / width;
                        zycVar.d = bs1.x(f12, f13, 2.0f, zycVar.d);
                        zycVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = zycVar.f;
                        float f15 = width * f14;
                        zycVar.c = bs1.x(f14, f15, 2.0f, zycVar.c);
                        zycVar.f = f15;
                    }
                }
            }
            setupMatrix(zycVar);
        }

        private void initTextEntity(final zyc zycVar) {
            int i;
            int i2;
            int i3;
            p24[] p24VarArr;
            Typeface b;
            final f14 f14Var = new f14(org.telegram.messenger.a.b);
            f14Var.getPaint().setAntiAlias(true);
            f14Var.K = false;
            f14Var.setBackgroundColor(0);
            f14Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
            ob8 ob8Var = zycVar.n;
            if (ob8Var != null && (b = ob8Var.b()) != null) {
                f14Var.setTypeface(b);
            }
            f14Var.setTextSize(0, zycVar.m);
            SpannableString spannableString = new SpannableString(zycVar.j);
            ArrayList arrayList = zycVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final yyc yycVar = (yyc) arrayList.get(i4);
                if (yycVar.a != null) {
                    zyc zycVar2 = new zyc();
                    yycVar.b = zycVar2;
                    zycVar2.j = yycVar.a;
                    zycVar2.b = yycVar.c;
                    co coVar = new co(0L, 1.0f, f14Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            zyc zycVar3 = zycVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (f14Var.getPaddingLeft() + f)) / zycVar3.q) * zycVar3.f) + zycVar.c;
                            float f2 = zycVar3.d;
                            zyc zycVar4 = zycVar;
                            float f3 = zycVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (f14Var.getPaddingTop() + i8)) / zycVar4.r) * f3) + f2;
                            if (zycVar4.e != 0.0f) {
                                float f4 = (zycVar4.f / 2.0f) + zycVar4.c;
                                float f5 = (f3 / 2.0f) + zycVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-zycVar.e) * d) - (Math.sin(-zycVar.e) * d2))) + f4;
                                paddingTop = (((float) k09.d(-zycVar.e, d2, Math.sin(-zycVar.e) * d)) * f6) + f5;
                            }
                            zyc zycVar5 = yycVar.b;
                            float f7 = this.measuredSize;
                            zyc zycVar6 = zycVar;
                            float f8 = (f7 / zycVar6.q) * zycVar6.f;
                            zycVar5.f = f8;
                            float f9 = (f7 / zycVar6.r) * zycVar6.g;
                            zycVar5.g = f9;
                            zycVar5.c = paddingLeft - (f8 / 2.0f);
                            zycVar5.d = paddingTop - (f9 / 2.0f);
                            zycVar5.e = zycVar6.e;
                            if (zycVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(zycVar5);
                            }
                        }
                    };
                    int i6 = yycVar.offset;
                    spannableString.setSpan(coVar, i6, yycVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = s24.m(spannableString, f14Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (p24VarArr = (p24[]) ((Spanned) m).getSpans(0, m.length(), p24.class)) != null) {
                for (p24 p24Var : p24VarArr) {
                    p24Var.b = 0.85f;
                }
            }
            f14Var.setText(m);
            f14Var.setTextColor(zycVar.l);
            int i7 = zycVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            f14Var.setGravity(i);
            int i8 = zycVar.p;
            if (i8 != 1) {
                boolean z = uo6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            f14Var.setTextAlignment(i2);
            f14Var.setHorizontallyScrolling(false);
            f14Var.setImeOptions(268435456);
            f14Var.setFocusableInTouchMode(true);
            f14Var.setInputType(f14Var.getInputType() | 16384);
            setBreakStrategy(f14Var);
            byte b2 = zycVar.b;
            int i9 = -1;
            if (b2 == 0) {
                f14Var.setFrameColor(zycVar.l);
                if (cn.B(zycVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                f14Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (cn.B(zycVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                f14Var.setFrameColor(i3);
                f14Var.setTextColor(zycVar.l);
            } else if (b2 == 2) {
                if (cn.B(zycVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                f14Var.setFrameColor(i9);
                f14Var.setTextColor(zycVar.l);
            } else if (b2 == 3) {
                f14Var.setFrameColor(0);
                f14Var.setTextColor(zycVar.l);
            }
            f14Var.measure(View.MeasureSpec.makeMeasureSpec(zycVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(zycVar.r, 1073741824));
            f14Var.layout(0, 0, zycVar.q, zycVar.r);
            zycVar.G = Bitmap.createBitmap(zycVar.q, zycVar.r, Bitmap.Config.ARGB_8888);
            f14Var.draw(new Canvas(zycVar.G));
            setupMatrix(zycVar);
        }

        private void setupMatrix(zyc zycVar) {
            ho hoVar;
            Matrix matrix = new Matrix();
            zycVar.H = matrix;
            Bitmap bitmap = zycVar.G;
            if (bitmap == null && (hoVar = zycVar.K) != null) {
                eo eoVar = hoVar.w;
                bitmap = eoVar != null ? eoVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (zycVar.a != 1 && (zycVar.b & 2) != 0) {
                zycVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            zycVar.H.postScale(zycVar.f * this.W, zycVar.g * this.H);
            zycVar.H.postTranslate(zycVar.c * this.W, zycVar.d * this.H);
            zycVar.H.postRotate((float) (((-zycVar.e) / 3.141592653589793d) * 180.0d), ((zycVar.f / 2.0f) + zycVar.c) * this.W, ((zycVar.g / 2.0f) + zycVar.d) * this.H);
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
                zyc zycVar = this.mediaEntities.get(i2);
                drawEntity(canvas, zycVar, zycVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(f14 f14Var) {
            f14Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
