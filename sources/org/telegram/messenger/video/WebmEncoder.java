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
        private final ArrayList<ohc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<ohc> arrayList = new ArrayList<>();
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
                ohc ohcVar = this.mediaEntities.get(i3);
                byte b = ohcVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(ohcVar);
                    }
                } else {
                    initStickerEntity(ohcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(ohc ohcVar, Bitmap bitmap, int i) {
            if (bitmap != null && ohcVar != null) {
                if (ohcVar.s != 0.0f || i != 0) {
                    if (ohcVar.M == null) {
                        ohcVar.M = new Canvas(bitmap);
                    }
                    if (ohcVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * ohcVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        ohcVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        ohcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, ohc ohcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            ohc ohcVar2;
            ln lnVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = ohcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = ohcVar.G;
                if (bitmap2 != null && ohcVar.Y > 0 && ohcVar.Z > 0) {
                    rLottieNative.c((int) ohcVar.E, bitmap2, true);
                    Bitmap bitmap3 = ohcVar.G;
                    if ((ohcVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(ohcVar, bitmap3, i);
                    canvas.drawBitmap(ohcVar.G, ohcVar.H, this.bitmapPaint);
                    float f = ohcVar.E + ohcVar.F;
                    ohcVar.E = f;
                    if (f >= ohcVar.D.a[0]) {
                        ohcVar.E = 0.0f;
                    }
                }
            } else if (ohcVar.K != null) {
                float f2 = ohcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + ohcVar.F;
                ohcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    lnVar = ohcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    lnVar.r(true);
                    i4--;
                }
                in inVar = lnVar.w;
                if (inVar != null) {
                    bitmap = inVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, ohcVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(ohcVar.G, ohcVar.H, this.bitmapPaint);
                ArrayList arrayList = ohcVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < ohcVar.k.size()) {
                        nhc nhcVar = (nhc) ohcVar.k.get(i2);
                        if (nhcVar == null || (ohcVar2 = nhcVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, ohcVar2, ohcVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(ohc ohcVar) {
            float f;
            int i = (int) (ohcVar.f * this.W);
            ohcVar.Y = i;
            int i2 = (int) (ohcVar.g * this.H);
            ohcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                ohcVar.Z = i2;
                ohcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                ohcVar.Y = i;
                ohcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = ohcVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    ohcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(ohcVar.j, null, null, null, 0, null);
                    ohcVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    ohcVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                ohcVar.L = false;
                ln lnVar = new ln(new File(ohcVar.j), true, 0L, 0, null, null, null, 0L, aec.t0, true, 512, 512, null, 0, true);
                ohcVar.K = lnVar;
                ohcVar.F = lnVar.d[5] / this.fps;
                ohcVar.E = 1.0f;
                lnVar.r(true);
            } else {
                String str = ohcVar.j;
                if (!TextUtils.isEmpty(ohcVar.t) && (ohcVar.b & 16) != 0) {
                    str = ohcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (ohcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                ohcVar.G = decodeFile;
                if (ohcVar.a == 2 && decodeFile != null) {
                    ohcVar.s = hm.L(12.0f) / Math.min(ohcVar.q, ohcVar.r);
                    Pair N0 = hm.N0(ohcVar.j);
                    ohcVar.e = (float) (ohcVar.e - Math.toRadians(((Integer) N0.first).intValue()));
                    if ((((Integer) N0.first).intValue() / 90) % 2 == 1) {
                        float f2 = ohcVar.c;
                        float f3 = ohcVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = ohcVar.d;
                        float f6 = ohcVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        ohcVar.f = f11;
                        ohcVar.g = f10;
                        ohcVar.c = f4 - (f11 / 2.0f);
                        ohcVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(ohcVar, ohcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / ohcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = ohcVar.g;
                        float f13 = f12 / width;
                        ohcVar.d = bq1.z(f12, f13, 2.0f, ohcVar.d);
                        ohcVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = ohcVar.f;
                        float f15 = width * f14;
                        ohcVar.c = bq1.z(f14, f15, 2.0f, ohcVar.c);
                        ohcVar.f = f15;
                    }
                }
            }
            setupMatrix(ohcVar);
        }

        private void initTextEntity(final ohc ohcVar) {
            int i;
            int i2;
            int i3;
            rw3[] rw3VarArr;
            Typeface b;
            final rv3 rv3Var = new rv3(org.telegram.messenger.a.b);
            rv3Var.getPaint().setAntiAlias(true);
            rv3Var.H = false;
            rv3Var.setBackgroundColor(0);
            rv3Var.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
            dy7 dy7Var = ohcVar.n;
            if (dy7Var != null && (b = dy7Var.b()) != null) {
                rv3Var.setTypeface(b);
            }
            rv3Var.setTextSize(0, ohcVar.m);
            SpannableString spannableString = new SpannableString(ohcVar.j);
            ArrayList arrayList = ohcVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final nhc nhcVar = (nhc) arrayList.get(i4);
                if (nhcVar.a != null) {
                    ohc ohcVar2 = new ohc();
                    nhcVar.b = ohcVar2;
                    ohcVar2.j = nhcVar.a;
                    ohcVar2.b = nhcVar.c;
                    hn hnVar = new hn(0L, 1.0f, rv3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            ohc ohcVar3 = ohcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (rv3Var.getPaddingLeft() + f)) / ohcVar3.q) * ohcVar3.f) + ohcVar.c;
                            float f2 = ohcVar3.d;
                            ohc ohcVar4 = ohcVar;
                            float f3 = ohcVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (rv3Var.getPaddingTop() + i8)) / ohcVar4.r) * f3) + f2;
                            if (ohcVar4.e != 0.0f) {
                                float f4 = (ohcVar4.f / 2.0f) + ohcVar4.c;
                                float f5 = (f3 / 2.0f) + ohcVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-ohcVar.e) * d) - (Math.sin(-ohcVar.e) * d2))) + f4;
                                paddingTop = (((float) um8.d(-ohcVar.e, d2, Math.sin(-ohcVar.e) * d)) * f6) + f5;
                            }
                            ohc ohcVar5 = nhcVar.b;
                            float f7 = this.measuredSize;
                            ohc ohcVar6 = ohcVar;
                            float f8 = (f7 / ohcVar6.q) * ohcVar6.f;
                            ohcVar5.f = f8;
                            float f9 = (f7 / ohcVar6.r) * ohcVar6.g;
                            ohcVar5.g = f9;
                            ohcVar5.c = paddingLeft - (f8 / 2.0f);
                            ohcVar5.d = paddingTop - (f9 / 2.0f);
                            ohcVar5.e = ohcVar6.e;
                            if (ohcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(ohcVar5);
                            }
                        }
                    };
                    int i6 = nhcVar.offset;
                    spannableString.setSpan(hnVar, i6, nhcVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = uw3.m(spannableString, rv3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (rw3VarArr = (rw3[]) ((Spanned) m).getSpans(0, m.length(), rw3.class)) != null) {
                for (rw3 rw3Var : rw3VarArr) {
                    rw3Var.b = 0.85f;
                }
            }
            rv3Var.setText(m);
            rv3Var.setTextColor(ohcVar.l);
            int i7 = ohcVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            rv3Var.setGravity(i);
            int i8 = ohcVar.p;
            if (i8 != 1) {
                boolean z = nd6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            rv3Var.setTextAlignment(i2);
            rv3Var.setHorizontallyScrolling(false);
            rv3Var.setImeOptions(268435456);
            rv3Var.setFocusableInTouchMode(true);
            rv3Var.setInputType(rv3Var.getInputType() | 16384);
            setBreakStrategy(rv3Var);
            byte b2 = ohcVar.b;
            int i9 = -1;
            if (b2 == 0) {
                rv3Var.setFrameColor(ohcVar.l);
                if (hm.B(ohcVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                rv3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (hm.B(ohcVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                rv3Var.setFrameColor(i3);
                rv3Var.setTextColor(ohcVar.l);
            } else if (b2 == 2) {
                if (hm.B(ohcVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                rv3Var.setFrameColor(i9);
                rv3Var.setTextColor(ohcVar.l);
            } else if (b2 == 3) {
                rv3Var.setFrameColor(0);
                rv3Var.setTextColor(ohcVar.l);
            }
            rv3Var.measure(View.MeasureSpec.makeMeasureSpec(ohcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(ohcVar.r, 1073741824));
            rv3Var.layout(0, 0, ohcVar.q, ohcVar.r);
            ohcVar.G = Bitmap.createBitmap(ohcVar.q, ohcVar.r, Bitmap.Config.ARGB_8888);
            rv3Var.draw(new Canvas(ohcVar.G));
            setupMatrix(ohcVar);
        }

        private void setupMatrix(ohc ohcVar) {
            ln lnVar;
            Matrix matrix = new Matrix();
            ohcVar.H = matrix;
            Bitmap bitmap = ohcVar.G;
            if (bitmap == null && (lnVar = ohcVar.K) != null) {
                in inVar = lnVar.w;
                bitmap = inVar != null ? inVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (ohcVar.a != 1 && (ohcVar.b & 2) != 0) {
                ohcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            ohcVar.H.postScale(ohcVar.f * this.W, ohcVar.g * this.H);
            ohcVar.H.postTranslate(ohcVar.c * this.W, ohcVar.d * this.H);
            ohcVar.H.postRotate((float) (((-ohcVar.e) / 3.141592653589793d) * 180.0d), ((ohcVar.f / 2.0f) + ohcVar.c) * this.W, ((ohcVar.g / 2.0f) + ohcVar.d) * this.H);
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
                ohc ohcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, ohcVar, ohcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(rv3 rv3Var) {
            rv3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
