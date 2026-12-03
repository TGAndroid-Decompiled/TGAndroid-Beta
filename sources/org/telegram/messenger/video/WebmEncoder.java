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
        private final ArrayList<nkc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<nkc> arrayList = new ArrayList<>();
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
                nkc nkcVar = this.mediaEntities.get(i3);
                byte b = nkcVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(nkcVar);
                    }
                } else {
                    initStickerEntity(nkcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(nkc nkcVar, Bitmap bitmap, int i) {
            if (bitmap != null && nkcVar != null) {
                if (nkcVar.s != 0.0f || i != 0) {
                    if (nkcVar.M == null) {
                        nkcVar.M = new Canvas(bitmap);
                    }
                    if (nkcVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * nkcVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        nkcVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        nkcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, nkc nkcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            nkc nkcVar2;
            tm tmVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = nkcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = nkcVar.G;
                if (bitmap2 != null && nkcVar.Y > 0 && nkcVar.Z > 0) {
                    rLottieNative.c((int) nkcVar.E, bitmap2, true);
                    Bitmap bitmap3 = nkcVar.G;
                    if ((nkcVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(nkcVar, bitmap3, i);
                    canvas.drawBitmap(nkcVar.G, nkcVar.H, this.bitmapPaint);
                    float f = nkcVar.E + nkcVar.F;
                    nkcVar.E = f;
                    if (f >= nkcVar.D.a[0]) {
                        nkcVar.E = 0.0f;
                    }
                }
            } else if (nkcVar.K != null) {
                float f2 = nkcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + nkcVar.F;
                nkcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    tmVar = nkcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    tmVar.r(true);
                    i4--;
                }
                qm qmVar = tmVar.w;
                if (qmVar != null) {
                    bitmap = qmVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, nkcVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(nkcVar.G, nkcVar.H, this.bitmapPaint);
                ArrayList arrayList = nkcVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < nkcVar.k.size()) {
                        mkc mkcVar = (mkc) nkcVar.k.get(i2);
                        if (mkcVar == null || (nkcVar2 = mkcVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, nkcVar2, nkcVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(nkc nkcVar) {
            float f;
            int i = (int) (nkcVar.f * this.W);
            nkcVar.Y = i;
            int i2 = (int) (nkcVar.g * this.H);
            nkcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                nkcVar.Z = i2;
                nkcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                nkcVar.Y = i;
                nkcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = nkcVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    nkcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(nkcVar.j, null, null, null, 0, null);
                    nkcVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    nkcVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                nkcVar.L = false;
                tm tmVar = new tm(new File(nkcVar.j), true, 0L, 0, null, null, null, 0L, ygc.t0, true, 512, 512, null, 0, true);
                nkcVar.K = tmVar;
                nkcVar.F = tmVar.d[5] / this.fps;
                nkcVar.E = 1.0f;
                tmVar.r(true);
            } else {
                String str = nkcVar.j;
                if (!TextUtils.isEmpty(nkcVar.t) && (nkcVar.b & 16) != 0) {
                    str = nkcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (nkcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                nkcVar.G = decodeFile;
                if (nkcVar.a == 2 && decodeFile != null) {
                    nkcVar.s = pl.M(12.0f) / Math.min(nkcVar.q, nkcVar.r);
                    Pair O0 = pl.O0(nkcVar.j);
                    nkcVar.e = (float) (nkcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = nkcVar.c;
                        float f3 = nkcVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = nkcVar.d;
                        float f6 = nkcVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        nkcVar.f = f11;
                        nkcVar.g = f10;
                        nkcVar.c = f4 - (f11 / 2.0f);
                        nkcVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(nkcVar, nkcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / nkcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = nkcVar.g;
                        float f13 = f12 / width;
                        nkcVar.d = dq1.z(f12, f13, 2.0f, nkcVar.d);
                        nkcVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = nkcVar.f;
                        float f15 = width * f14;
                        nkcVar.c = dq1.z(f14, f15, 2.0f, nkcVar.c);
                        nkcVar.f = f15;
                    }
                }
            }
            setupMatrix(nkcVar);
        }

        private void initTextEntity(final nkc nkcVar) {
            int i;
            int i2;
            int i3;
            qx3[] qx3VarArr;
            Typeface b;
            final pw3 pw3Var = new pw3(org.telegram.messenger.a.b);
            pw3Var.getPaint().setAntiAlias(true);
            pw3Var.H = false;
            pw3Var.setBackgroundColor(0);
            pw3Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
            u08 u08Var = nkcVar.n;
            if (u08Var != null && (b = u08Var.b()) != null) {
                pw3Var.setTypeface(b);
            }
            pw3Var.setTextSize(0, nkcVar.m);
            SpannableString spannableString = new SpannableString(nkcVar.j);
            ArrayList arrayList = nkcVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final mkc mkcVar = (mkc) arrayList.get(i4);
                if (mkcVar.a != null) {
                    nkc nkcVar2 = new nkc();
                    mkcVar.b = nkcVar2;
                    nkcVar2.j = mkcVar.a;
                    nkcVar2.b = mkcVar.c;
                    pm pmVar = new pm(0L, 1.0f, pw3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            nkc nkcVar3 = nkcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (pw3Var.getPaddingLeft() + f)) / nkcVar3.q) * nkcVar3.f) + nkcVar.c;
                            float f2 = nkcVar3.d;
                            nkc nkcVar4 = nkcVar;
                            float f3 = nkcVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (pw3Var.getPaddingTop() + i8)) / nkcVar4.r) * f3) + f2;
                            if (nkcVar4.e != 0.0f) {
                                float f4 = (nkcVar4.f / 2.0f) + nkcVar4.c;
                                float f5 = (f3 / 2.0f) + nkcVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-nkcVar.e) * d) - (Math.sin(-nkcVar.e) * d2))) + f4;
                                paddingTop = (((float) op8.d(-nkcVar.e, d2, Math.sin(-nkcVar.e) * d)) * f6) + f5;
                            }
                            nkc nkcVar5 = mkcVar.b;
                            float f7 = this.measuredSize;
                            nkc nkcVar6 = nkcVar;
                            float f8 = (f7 / nkcVar6.q) * nkcVar6.f;
                            nkcVar5.f = f8;
                            float f9 = (f7 / nkcVar6.r) * nkcVar6.g;
                            nkcVar5.g = f9;
                            nkcVar5.c = paddingLeft - (f8 / 2.0f);
                            nkcVar5.d = paddingTop - (f9 / 2.0f);
                            nkcVar5.e = nkcVar6.e;
                            if (nkcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(nkcVar5);
                            }
                        }
                    };
                    int i6 = mkcVar.offset;
                    spannableString.setSpan(pmVar, i6, mkcVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = tx3.m(spannableString, pw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (qx3VarArr = (qx3[]) ((Spanned) m).getSpans(0, m.length(), qx3.class)) != null) {
                for (qx3 qx3Var : qx3VarArr) {
                    qx3Var.b = 0.85f;
                }
            }
            pw3Var.setText(m);
            pw3Var.setTextColor(nkcVar.l);
            int i7 = nkcVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            pw3Var.setGravity(i);
            int i8 = nkcVar.p;
            if (i8 != 1) {
                boolean z = qf6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            pw3Var.setTextAlignment(i2);
            pw3Var.setHorizontallyScrolling(false);
            pw3Var.setImeOptions(268435456);
            pw3Var.setFocusableInTouchMode(true);
            pw3Var.setInputType(pw3Var.getInputType() | 16384);
            setBreakStrategy(pw3Var);
            byte b2 = nkcVar.b;
            int i9 = -1;
            if (b2 == 0) {
                pw3Var.setFrameColor(nkcVar.l);
                if (pl.B(nkcVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                pw3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (pl.B(nkcVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                pw3Var.setFrameColor(i3);
                pw3Var.setTextColor(nkcVar.l);
            } else if (b2 == 2) {
                if (pl.B(nkcVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                pw3Var.setFrameColor(i9);
                pw3Var.setTextColor(nkcVar.l);
            } else if (b2 == 3) {
                pw3Var.setFrameColor(0);
                pw3Var.setTextColor(nkcVar.l);
            }
            pw3Var.measure(View.MeasureSpec.makeMeasureSpec(nkcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(nkcVar.r, 1073741824));
            pw3Var.layout(0, 0, nkcVar.q, nkcVar.r);
            nkcVar.G = Bitmap.createBitmap(nkcVar.q, nkcVar.r, Bitmap.Config.ARGB_8888);
            pw3Var.draw(new Canvas(nkcVar.G));
            setupMatrix(nkcVar);
        }

        private void setupMatrix(nkc nkcVar) {
            tm tmVar;
            Matrix matrix = new Matrix();
            nkcVar.H = matrix;
            Bitmap bitmap = nkcVar.G;
            if (bitmap == null && (tmVar = nkcVar.K) != null) {
                qm qmVar = tmVar.w;
                bitmap = qmVar != null ? qmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (nkcVar.a != 1 && (nkcVar.b & 2) != 0) {
                nkcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            nkcVar.H.postScale(nkcVar.f * this.W, nkcVar.g * this.H);
            nkcVar.H.postTranslate(nkcVar.c * this.W, nkcVar.d * this.H);
            nkcVar.H.postRotate((float) (((-nkcVar.e) / 3.141592653589793d) * 180.0d), ((nkcVar.f / 2.0f) + nkcVar.c) * this.W, ((nkcVar.g / 2.0f) + nkcVar.d) * this.H);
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
                nkc nkcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, nkcVar, nkcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(pw3 pw3Var) {
            pw3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
