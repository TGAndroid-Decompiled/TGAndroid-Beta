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
        private final ArrayList<wdf> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<wdf> arrayList = new ArrayList<>();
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
                wdf wdfVar = this.mediaEntities.get(i3);
                byte b = wdfVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(wdfVar);
                    }
                } else {
                    initStickerEntity(wdfVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(wdf wdfVar, Bitmap bitmap, int i) {
            if (bitmap != null && wdfVar != null) {
                if (wdfVar.s != 0.0f || i != 0) {
                    if (wdfVar.M == null) {
                        wdfVar.M = new Canvas(bitmap);
                    }
                    if (wdfVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * wdfVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        wdfVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        wdfVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, wdf wdfVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            wdf wdfVar2;
            rn rnVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = wdfVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = wdfVar.G;
                if (bitmap2 != null && wdfVar.Y > 0 && wdfVar.Z > 0) {
                    rLottieNative.c((int) wdfVar.E, bitmap2, true);
                    Bitmap bitmap3 = wdfVar.G;
                    if ((wdfVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(wdfVar, bitmap3, i);
                    canvas.drawBitmap(wdfVar.G, wdfVar.H, this.bitmapPaint);
                    float f = wdfVar.E + wdfVar.F;
                    wdfVar.E = f;
                    if (f >= wdfVar.D.a[0]) {
                        wdfVar.E = 0.0f;
                    }
                }
            } else if (wdfVar.K != null) {
                float f2 = wdfVar.E;
                int i3 = (int) f2;
                float f3 = f2 + wdfVar.F;
                wdfVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    rnVar = wdfVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    rnVar.r(true);
                    i4--;
                }
                on onVar = rnVar.w;
                if (onVar != null) {
                    bitmap = onVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, wdfVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(wdfVar.G, wdfVar.H, this.bitmapPaint);
                ArrayList arrayList = wdfVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < wdfVar.k.size()) {
                        vdf vdfVar = (vdf) wdfVar.k.get(i2);
                        if (vdfVar == null || (wdfVar2 = vdfVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, wdfVar2, wdfVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(wdf wdfVar) {
            float f;
            int i = (int) (wdfVar.f * this.W);
            wdfVar.Y = i;
            int i2 = (int) (wdfVar.g * this.H);
            wdfVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                wdfVar.Z = i2;
                wdfVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                wdfVar.Y = i;
                wdfVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = wdfVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    wdfVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(wdfVar.j, null, null, null, 0, null);
                    wdfVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    wdfVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                wdfVar.L = false;
                rn rnVar = new rn(new File(wdfVar.j), true, 0L, 0, null, null, null, 0L, t9f.w0, true, 512, 512, null, 0, true);
                wdfVar.K = rnVar;
                wdfVar.F = rnVar.d[5] / this.fps;
                wdfVar.E = 1.0f;
                rnVar.r(true);
            } else {
                String str = wdfVar.j;
                if (!TextUtils.isEmpty(wdfVar.t) && (wdfVar.b & 16) != 0) {
                    str = wdfVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (wdfVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                wdfVar.G = decodeFile;
                if (wdfVar.a == 2 && decodeFile != null) {
                    wdfVar.s = nm.M(12.0f) / Math.min(wdfVar.q, wdfVar.r);
                    Pair P0 = nm.P0(wdfVar.j);
                    wdfVar.e = (float) (wdfVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f2 = wdfVar.c;
                        float f3 = wdfVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = wdfVar.d;
                        float f6 = wdfVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        wdfVar.f = f11;
                        wdfVar.g = f10;
                        wdfVar.c = f4 - (f11 / 2.0f);
                        wdfVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(wdfVar, wdfVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / wdfVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = wdfVar.g;
                        float f13 = f12 / width;
                        wdfVar.d = oq1.x(f12, f13, 2.0f, wdfVar.d);
                        wdfVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = wdfVar.f;
                        float f15 = width * f14;
                        wdfVar.c = oq1.x(f14, f15, 2.0f, wdfVar.c);
                        wdfVar.f = f15;
                    }
                }
            }
            setupMatrix(wdfVar);
        }

        private void initTextEntity(final wdf wdfVar) {
            int i;
            int i2;
            int i3;
            lz3[] lz3VarArr;
            Typeface b;
            final by3 by3Var = new by3(org.telegram.messenger.a.b);
            by3Var.getPaint().setAntiAlias(true);
            by3Var.K = false;
            by3Var.setBackgroundColor(0);
            by3Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
            i68 i68Var = wdfVar.n;
            if (i68Var != null && (b = i68Var.b()) != null) {
                by3Var.setTypeface(b);
            }
            by3Var.setTextSize(0, wdfVar.m);
            SpannableString spannableString = new SpannableString(wdfVar.j);
            ArrayList arrayList = wdfVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final vdf vdfVar = (vdf) arrayList.get(i4);
                if (vdfVar.a != null) {
                    wdf wdfVar2 = new wdf();
                    vdfVar.b = wdfVar2;
                    wdfVar2.j = vdfVar.a;
                    wdfVar2.b = vdfVar.c;
                    nn nnVar = new nn(0L, 1.0f, by3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            wdf wdfVar3 = wdfVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (by3Var.getPaddingLeft() + f)) / wdfVar3.q) * wdfVar3.f) + wdfVar.c;
                            float f2 = wdfVar3.d;
                            wdf wdfVar4 = wdfVar;
                            float f3 = wdfVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (by3Var.getPaddingTop() + i8)) / wdfVar4.r) * f3) + f2;
                            if (wdfVar4.e != 0.0f) {
                                float f4 = (wdfVar4.f / 2.0f) + wdfVar4.c;
                                float f5 = (f3 / 2.0f) + wdfVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-wdfVar.e) * d) - (Math.sin(-wdfVar.e) * d2))) + f4;
                                paddingTop = (((float) nu8.d(-wdfVar.e, d2, Math.sin(-wdfVar.e) * d)) * f6) + f5;
                            }
                            wdf wdfVar5 = vdfVar.b;
                            float f7 = this.measuredSize;
                            wdf wdfVar6 = wdfVar;
                            float f8 = (f7 / wdfVar6.q) * wdfVar6.f;
                            wdfVar5.f = f8;
                            float f9 = (f7 / wdfVar6.r) * wdfVar6.g;
                            wdfVar5.g = f9;
                            wdfVar5.c = paddingLeft - (f8 / 2.0f);
                            wdfVar5.d = paddingTop - (f9 / 2.0f);
                            wdfVar5.e = wdfVar6.e;
                            if (wdfVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(wdfVar5);
                            }
                        }
                    };
                    int i6 = vdfVar.offset;
                    spannableString.setSpan(nnVar, i6, vdfVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = oz3.m(spannableString, by3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (lz3VarArr = (lz3[]) ((Spanned) m).getSpans(0, m.length(), lz3.class)) != null) {
                for (lz3 lz3Var : lz3VarArr) {
                    lz3Var.b = 0.85f;
                }
            }
            by3Var.setText(m);
            by3Var.setTextColor(wdfVar.l);
            int i7 = wdfVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            by3Var.setGravity(i);
            int i8 = wdfVar.p;
            if (i8 != 1) {
                boolean z = fj6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            by3Var.setTextAlignment(i2);
            by3Var.setHorizontallyScrolling(false);
            by3Var.setImeOptions(268435456);
            by3Var.setFocusableInTouchMode(true);
            by3Var.setInputType(by3Var.getInputType() | 16384);
            setBreakStrategy(by3Var);
            byte b2 = wdfVar.b;
            int i9 = -1;
            if (b2 == 0) {
                by3Var.setFrameColor(wdfVar.l);
                if (nm.B(wdfVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                by3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (nm.B(wdfVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                by3Var.setFrameColor(i3);
                by3Var.setTextColor(wdfVar.l);
            } else if (b2 == 2) {
                if (nm.B(wdfVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                by3Var.setFrameColor(i9);
                by3Var.setTextColor(wdfVar.l);
            } else if (b2 == 3) {
                by3Var.setFrameColor(0);
                by3Var.setTextColor(wdfVar.l);
            }
            by3Var.measure(View.MeasureSpec.makeMeasureSpec(wdfVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(wdfVar.r, 1073741824));
            by3Var.layout(0, 0, wdfVar.q, wdfVar.r);
            wdfVar.G = Bitmap.createBitmap(wdfVar.q, wdfVar.r, Bitmap.Config.ARGB_8888);
            by3Var.draw(new Canvas(wdfVar.G));
            setupMatrix(wdfVar);
        }

        private void setupMatrix(wdf wdfVar) {
            rn rnVar;
            Matrix matrix = new Matrix();
            wdfVar.H = matrix;
            Bitmap bitmap = wdfVar.G;
            if (bitmap == null && (rnVar = wdfVar.K) != null) {
                on onVar = rnVar.w;
                bitmap = onVar != null ? onVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (wdfVar.a != 1 && (wdfVar.b & 2) != 0) {
                wdfVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            wdfVar.H.postScale(wdfVar.f * this.W, wdfVar.g * this.H);
            wdfVar.H.postTranslate(wdfVar.c * this.W, wdfVar.d * this.H);
            wdfVar.H.postRotate((float) (((-wdfVar.e) / 3.141592653589793d) * 180.0d), ((wdfVar.f / 2.0f) + wdfVar.c) * this.W, ((wdfVar.g / 2.0f) + wdfVar.d) * this.H);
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
                wdf wdfVar = this.mediaEntities.get(i2);
                drawEntity(canvas, wdfVar, wdfVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(by3 by3Var) {
            by3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
