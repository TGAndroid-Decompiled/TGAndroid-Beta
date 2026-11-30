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
        private final ArrayList<dhc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<dhc> arrayList = new ArrayList<>();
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
                dhc dhcVar = this.mediaEntities.get(i3);
                byte b = dhcVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(dhcVar);
                    }
                } else {
                    initStickerEntity(dhcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(dhc dhcVar, Bitmap bitmap, int i) {
            if (bitmap != null && dhcVar != null) {
                if (dhcVar.s != 0.0f || i != 0) {
                    if (dhcVar.M == null) {
                        dhcVar.M = new Canvas(bitmap);
                    }
                    if (dhcVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * dhcVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        dhcVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        dhcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, dhc dhcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            dhc dhcVar2;
            km kmVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = dhcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = dhcVar.G;
                if (bitmap2 != null && dhcVar.Y > 0 && dhcVar.Z > 0) {
                    rLottieNative.c((int) dhcVar.E, bitmap2, true);
                    Bitmap bitmap3 = dhcVar.G;
                    if ((dhcVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(dhcVar, bitmap3, i);
                    canvas.drawBitmap(dhcVar.G, dhcVar.H, this.bitmapPaint);
                    float f = dhcVar.E + dhcVar.F;
                    dhcVar.E = f;
                    if (f >= dhcVar.D.a[0]) {
                        dhcVar.E = 0.0f;
                    }
                }
            } else if (dhcVar.K != null) {
                float f2 = dhcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + dhcVar.F;
                dhcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    kmVar = dhcVar.K;
                    if (i3 == i4) {
                        break;
                    }
                    kmVar.r(true);
                    i4--;
                }
                hm hmVar = kmVar.w;
                if (hmVar != null) {
                    bitmap = hmVar.b;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, dhcVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(dhcVar.G, dhcVar.H, this.bitmapPaint);
                ArrayList arrayList = dhcVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < dhcVar.k.size()) {
                        chc chcVar = (chc) dhcVar.k.get(i2);
                        if (chcVar == null || (dhcVar2 = chcVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, dhcVar2, dhcVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(dhc dhcVar) {
            float f;
            int i = (int) (dhcVar.f * this.W);
            dhcVar.Y = i;
            int i2 = (int) (dhcVar.g * this.H);
            dhcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                dhcVar.Z = i2;
                dhcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                dhcVar.Y = i;
                dhcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = dhcVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    dhcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(dhcVar.j, null, null, null, 0, null);
                    dhcVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    dhcVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                dhcVar.L = false;
                km kmVar = new km(new File(dhcVar.j), true, 0L, 0, null, null, null, 0L, pdc.t0, true, 512, 512, null, 0, true);
                dhcVar.K = kmVar;
                dhcVar.F = kmVar.d[5] / this.fps;
                dhcVar.E = 1.0f;
                kmVar.r(true);
            } else {
                String str = dhcVar.j;
                if (!TextUtils.isEmpty(dhcVar.t) && (dhcVar.b & 16) != 0) {
                    str = dhcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (dhcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                dhcVar.G = decodeFile;
                if (dhcVar.a == 2 && decodeFile != null) {
                    dhcVar.s = gl.M(12.0f) / Math.min(dhcVar.q, dhcVar.r);
                    Pair O0 = gl.O0(dhcVar.j);
                    dhcVar.e = (float) (dhcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = dhcVar.c;
                        float f3 = dhcVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = dhcVar.d;
                        float f6 = dhcVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        dhcVar.f = f11;
                        dhcVar.g = f10;
                        dhcVar.c = f4 - (f11 / 2.0f);
                        dhcVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(dhcVar, dhcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / dhcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = dhcVar.g;
                        float f13 = f12 / width;
                        dhcVar.d = dp1.z(f12, f13, 2.0f, dhcVar.d);
                        dhcVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = dhcVar.f;
                        float f15 = width * f14;
                        dhcVar.c = dp1.z(f14, f15, 2.0f, dhcVar.c);
                        dhcVar.f = f15;
                    }
                }
            }
            setupMatrix(dhcVar);
        }

        private void initTextEntity(final dhc dhcVar) {
            int i;
            int i2;
            int i3;
            vv3[] vv3VarArr;
            Typeface b;
            final tu3 tu3Var = new tu3(org.telegram.messenger.a.b);
            tu3Var.getPaint().setAntiAlias(true);
            tu3Var.H = false;
            tu3Var.setBackgroundColor(0);
            tu3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
            sx7 sx7Var = dhcVar.n;
            if (sx7Var != null && (b = sx7Var.b()) != null) {
                tu3Var.setTypeface(b);
            }
            tu3Var.setTextSize(0, dhcVar.m);
            SpannableString spannableString = new SpannableString(dhcVar.j);
            ArrayList arrayList = dhcVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final chc chcVar = (chc) arrayList.get(i4);
                if (chcVar.a != null) {
                    dhc dhcVar2 = new dhc();
                    chcVar.b = dhcVar2;
                    dhcVar2.j = chcVar.a;
                    dhcVar2.b = chcVar.c;
                    gm gmVar = new gm(0L, 1.0f, tu3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            dhc dhcVar3 = dhcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (tu3Var.getPaddingLeft() + f)) / dhcVar3.q) * dhcVar3.f) + dhcVar.c;
                            float f2 = dhcVar3.d;
                            dhc dhcVar4 = dhcVar;
                            float f3 = dhcVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (tu3Var.getPaddingTop() + i8)) / dhcVar4.r) * f3) + f2;
                            if (dhcVar4.e != 0.0f) {
                                float f4 = (dhcVar4.f / 2.0f) + dhcVar4.c;
                                float f5 = (f3 / 2.0f) + dhcVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-dhcVar.e) * d) - (Math.sin(-dhcVar.e) * d2))) + f4;
                                paddingTop = (((float) km8.d(-dhcVar.e, d2, Math.sin(-dhcVar.e) * d)) * f6) + f5;
                            }
                            dhc dhcVar5 = chcVar.b;
                            float f7 = this.measuredSize;
                            dhc dhcVar6 = dhcVar;
                            float f8 = (f7 / dhcVar6.q) * dhcVar6.f;
                            dhcVar5.f = f8;
                            float f9 = (f7 / dhcVar6.r) * dhcVar6.g;
                            dhcVar5.g = f9;
                            dhcVar5.c = paddingLeft - (f8 / 2.0f);
                            dhcVar5.d = paddingTop - (f9 / 2.0f);
                            dhcVar5.e = dhcVar6.e;
                            if (dhcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(dhcVar5);
                            }
                        }
                    };
                    int i6 = chcVar.offset;
                    spannableString.setSpan(gmVar, i6, chcVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = yv3.m(spannableString, tu3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (vv3VarArr = (vv3[]) ((Spanned) m).getSpans(0, m.length(), vv3.class)) != null) {
                for (vv3 vv3Var : vv3VarArr) {
                    vv3Var.b = 0.85f;
                }
            }
            tu3Var.setText(m);
            tu3Var.setTextColor(dhcVar.l);
            int i7 = dhcVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            tu3Var.setGravity(i);
            int i8 = dhcVar.p;
            if (i8 != 1) {
                boolean z = sc6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            tu3Var.setTextAlignment(i2);
            tu3Var.setHorizontallyScrolling(false);
            tu3Var.setImeOptions(268435456);
            tu3Var.setFocusableInTouchMode(true);
            tu3Var.setInputType(tu3Var.getInputType() | 16384);
            setBreakStrategy(tu3Var);
            byte b2 = dhcVar.b;
            int i9 = -1;
            if (b2 == 0) {
                tu3Var.setFrameColor(dhcVar.l);
                if (gl.B(dhcVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                tu3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (gl.B(dhcVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                tu3Var.setFrameColor(i3);
                tu3Var.setTextColor(dhcVar.l);
            } else if (b2 == 2) {
                if (gl.B(dhcVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                tu3Var.setFrameColor(i9);
                tu3Var.setTextColor(dhcVar.l);
            } else if (b2 == 3) {
                tu3Var.setFrameColor(0);
                tu3Var.setTextColor(dhcVar.l);
            }
            tu3Var.measure(View.MeasureSpec.makeMeasureSpec(dhcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(dhcVar.r, 1073741824));
            tu3Var.layout(0, 0, dhcVar.q, dhcVar.r);
            dhcVar.G = Bitmap.createBitmap(dhcVar.q, dhcVar.r, Bitmap.Config.ARGB_8888);
            tu3Var.draw(new Canvas(dhcVar.G));
            setupMatrix(dhcVar);
        }

        private void setupMatrix(dhc dhcVar) {
            km kmVar;
            Matrix matrix = new Matrix();
            dhcVar.H = matrix;
            Bitmap bitmap = dhcVar.G;
            if (bitmap == null && (kmVar = dhcVar.K) != null) {
                hm hmVar = kmVar.w;
                bitmap = hmVar != null ? hmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (dhcVar.a != 1 && (dhcVar.b & 2) != 0) {
                dhcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            dhcVar.H.postScale(dhcVar.f * this.W, dhcVar.g * this.H);
            dhcVar.H.postTranslate(dhcVar.c * this.W, dhcVar.d * this.H);
            dhcVar.H.postRotate((float) (((-dhcVar.e) / 3.141592653589793d) * 180.0d), ((dhcVar.f / 2.0f) + dhcVar.c) * this.W, ((dhcVar.g / 2.0f) + dhcVar.d) * this.H);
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
                dhc dhcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, dhcVar, dhcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(tu3 tu3Var) {
            tu3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
