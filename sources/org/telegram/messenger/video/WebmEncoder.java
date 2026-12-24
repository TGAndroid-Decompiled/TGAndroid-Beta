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
        private final ArrayList<l0d> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<l0d> arrayList = new ArrayList<>();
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
                l0d l0dVar = this.mediaEntities.get(i3);
                byte b = l0dVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(l0dVar);
                    }
                } else {
                    initStickerEntity(l0dVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(l0d l0dVar, Bitmap bitmap, int i) {
            if (bitmap != null && l0dVar != null) {
                if (l0dVar.s != 0.0f || i != 0) {
                    if (l0dVar.M == null) {
                        l0dVar.M = new Canvas(bitmap);
                    }
                    if (l0dVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * l0dVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        l0dVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        l0dVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, l0d l0dVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            l0d l0dVar2;
            ho hoVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = l0dVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = l0dVar.G;
                if (bitmap2 != null && l0dVar.Y > 0 && l0dVar.Z > 0) {
                    rLottieNative.c((int) l0dVar.E, bitmap2, true);
                    Bitmap bitmap3 = l0dVar.G;
                    if ((l0dVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(l0dVar, bitmap3, i);
                    canvas.drawBitmap(l0dVar.G, l0dVar.H, this.bitmapPaint);
                    float f = l0dVar.E + l0dVar.F;
                    l0dVar.E = f;
                    if (f >= l0dVar.D.a[0]) {
                        l0dVar.E = 0.0f;
                    }
                }
            } else if (l0dVar.K != null) {
                float f2 = l0dVar.E;
                int i3 = (int) f2;
                float f3 = f2 + l0dVar.F;
                l0dVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    hoVar = l0dVar.K;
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
                    canvas.drawBitmap(bitmap, l0dVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(l0dVar.G, l0dVar.H, this.bitmapPaint);
                ArrayList arrayList = l0dVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < l0dVar.k.size()) {
                        k0d k0dVar = (k0d) l0dVar.k.get(i2);
                        if (k0dVar == null || (l0dVar2 = k0dVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, l0dVar2, l0dVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(l0d l0dVar) {
            float f;
            int i = (int) (l0dVar.f * this.W);
            l0dVar.Y = i;
            int i2 = (int) (l0dVar.g * this.H);
            l0dVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                l0dVar.Z = i2;
                l0dVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                l0dVar.Y = i;
                l0dVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = l0dVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    l0dVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(l0dVar.j, null, null, null, 0, null);
                    l0dVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    l0dVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                l0dVar.L = false;
                ho hoVar = new ho(new File(l0dVar.j), true, 0L, 0, null, null, null, 0L, hwc.w0, true, 512, 512, null, 0, true);
                l0dVar.K = hoVar;
                l0dVar.F = hoVar.d[5] / this.fps;
                l0dVar.E = 1.0f;
                hoVar.r(true);
            } else {
                String str = l0dVar.j;
                if (!TextUtils.isEmpty(l0dVar.t) && (l0dVar.b & 16) != 0) {
                    str = l0dVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (l0dVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                l0dVar.G = decodeFile;
                if (l0dVar.a == 2 && decodeFile != null) {
                    l0dVar.s = cn.M(12.0f) / Math.min(l0dVar.q, l0dVar.r);
                    Pair P0 = cn.P0(l0dVar.j);
                    l0dVar.e = (float) (l0dVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f2 = l0dVar.c;
                        float f3 = l0dVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = l0dVar.d;
                        float f6 = l0dVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        l0dVar.f = f11;
                        l0dVar.g = f10;
                        l0dVar.c = f4 - (f11 / 2.0f);
                        l0dVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(l0dVar, l0dVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / l0dVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = l0dVar.g;
                        float f13 = f12 / width;
                        l0dVar.d = ds1.x(f12, f13, 2.0f, l0dVar.d);
                        l0dVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = l0dVar.f;
                        float f15 = width * f14;
                        l0dVar.c = ds1.x(f14, f15, 2.0f, l0dVar.c);
                        l0dVar.f = f15;
                    }
                }
            }
            setupMatrix(l0dVar);
        }

        private void initTextEntity(final l0d l0dVar) {
            int i;
            int i2;
            int i3;
            r24[] r24VarArr;
            Typeface b;
            final h14 h14Var = new h14(org.telegram.messenger.a.b);
            h14Var.getPaint().setAntiAlias(true);
            h14Var.K = false;
            h14Var.setBackgroundColor(0);
            h14Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
            nc8 nc8Var = l0dVar.n;
            if (nc8Var != null && (b = nc8Var.b()) != null) {
                h14Var.setTypeface(b);
            }
            h14Var.setTextSize(0, l0dVar.m);
            SpannableString spannableString = new SpannableString(l0dVar.j);
            ArrayList arrayList = l0dVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final k0d k0dVar = (k0d) arrayList.get(i4);
                if (k0dVar.a != null) {
                    l0d l0dVar2 = new l0d();
                    k0dVar.b = l0dVar2;
                    l0dVar2.j = k0dVar.a;
                    l0dVar2.b = k0dVar.c;
                    co coVar = new co(0L, 1.0f, h14Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            l0d l0dVar3 = l0dVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (h14Var.getPaddingLeft() + f)) / l0dVar3.q) * l0dVar3.f) + l0dVar.c;
                            float f2 = l0dVar3.d;
                            l0d l0dVar4 = l0dVar;
                            float f3 = l0dVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (h14Var.getPaddingTop() + i8)) / l0dVar4.r) * f3) + f2;
                            if (l0dVar4.e != 0.0f) {
                                float f4 = (l0dVar4.f / 2.0f) + l0dVar4.c;
                                float f5 = (f3 / 2.0f) + l0dVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-l0dVar.e) * d) - (Math.sin(-l0dVar.e) * d2))) + f4;
                                paddingTop = (((float) j19.d(-l0dVar.e, d2, Math.sin(-l0dVar.e) * d)) * f6) + f5;
                            }
                            l0d l0dVar5 = k0dVar.b;
                            float f7 = this.measuredSize;
                            l0d l0dVar6 = l0dVar;
                            float f8 = (f7 / l0dVar6.q) * l0dVar6.f;
                            l0dVar5.f = f8;
                            float f9 = (f7 / l0dVar6.r) * l0dVar6.g;
                            l0dVar5.g = f9;
                            l0dVar5.c = paddingLeft - (f8 / 2.0f);
                            l0dVar5.d = paddingTop - (f9 / 2.0f);
                            l0dVar5.e = l0dVar6.e;
                            if (l0dVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(l0dVar5);
                            }
                        }
                    };
                    int i6 = k0dVar.offset;
                    spannableString.setSpan(coVar, i6, k0dVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = u24.m(spannableString, h14Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (r24VarArr = (r24[]) ((Spanned) m).getSpans(0, m.length(), r24.class)) != null) {
                for (r24 r24Var : r24VarArr) {
                    r24Var.b = 0.85f;
                }
            }
            h14Var.setText(m);
            h14Var.setTextColor(l0dVar.l);
            int i7 = l0dVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            h14Var.setGravity(i);
            int i8 = l0dVar.p;
            if (i8 != 1) {
                boolean z = xo6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            h14Var.setTextAlignment(i2);
            h14Var.setHorizontallyScrolling(false);
            h14Var.setImeOptions(268435456);
            h14Var.setFocusableInTouchMode(true);
            h14Var.setInputType(h14Var.getInputType() | 16384);
            setBreakStrategy(h14Var);
            byte b2 = l0dVar.b;
            int i9 = -1;
            if (b2 == 0) {
                h14Var.setFrameColor(l0dVar.l);
                if (cn.B(l0dVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                h14Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (cn.B(l0dVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                h14Var.setFrameColor(i3);
                h14Var.setTextColor(l0dVar.l);
            } else if (b2 == 2) {
                if (cn.B(l0dVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                h14Var.setFrameColor(i9);
                h14Var.setTextColor(l0dVar.l);
            } else if (b2 == 3) {
                h14Var.setFrameColor(0);
                h14Var.setTextColor(l0dVar.l);
            }
            h14Var.measure(View.MeasureSpec.makeMeasureSpec(l0dVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(l0dVar.r, 1073741824));
            h14Var.layout(0, 0, l0dVar.q, l0dVar.r);
            l0dVar.G = Bitmap.createBitmap(l0dVar.q, l0dVar.r, Bitmap.Config.ARGB_8888);
            h14Var.draw(new Canvas(l0dVar.G));
            setupMatrix(l0dVar);
        }

        private void setupMatrix(l0d l0dVar) {
            ho hoVar;
            Matrix matrix = new Matrix();
            l0dVar.H = matrix;
            Bitmap bitmap = l0dVar.G;
            if (bitmap == null && (hoVar = l0dVar.K) != null) {
                eo eoVar = hoVar.w;
                bitmap = eoVar != null ? eoVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (l0dVar.a != 1 && (l0dVar.b & 2) != 0) {
                l0dVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            l0dVar.H.postScale(l0dVar.f * this.W, l0dVar.g * this.H);
            l0dVar.H.postTranslate(l0dVar.c * this.W, l0dVar.d * this.H);
            l0dVar.H.postRotate((float) (((-l0dVar.e) / 3.141592653589793d) * 180.0d), ((l0dVar.f / 2.0f) + l0dVar.c) * this.W, ((l0dVar.g / 2.0f) + l0dVar.d) * this.H);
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
                l0d l0dVar = this.mediaEntities.get(i2);
                drawEntity(canvas, l0dVar, l0dVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(h14 h14Var) {
            h14Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
