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
        private final ArrayList<baf> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<baf> arrayList = new ArrayList<>();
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
                baf bafVar = this.mediaEntities.get(i3);
                byte b = bafVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(bafVar);
                    }
                } else {
                    initStickerEntity(bafVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(baf bafVar, Bitmap bitmap, int i) {
            if (bitmap != null && bafVar != null) {
                if (bafVar.s != 0.0f || i != 0) {
                    if (bafVar.M == null) {
                        bafVar.M = new Canvas(bitmap);
                    }
                    if (bafVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * bafVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        bafVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        bafVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, baf bafVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            baf bafVar2;
            rn rnVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = bafVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = bafVar.G;
                if (bitmap2 != null && bafVar.Y > 0 && bafVar.Z > 0) {
                    rLottieNative.c((int) bafVar.E, bitmap2, true);
                    Bitmap bitmap3 = bafVar.G;
                    if ((bafVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(bafVar, bitmap3, i);
                    canvas.drawBitmap(bafVar.G, bafVar.H, this.bitmapPaint);
                    float f = bafVar.E + bafVar.F;
                    bafVar.E = f;
                    if (f >= bafVar.D.a[0]) {
                        bafVar.E = 0.0f;
                    }
                }
            } else if (bafVar.K != null) {
                float f2 = bafVar.E;
                int i3 = (int) f2;
                float f3 = f2 + bafVar.F;
                bafVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    rnVar = bafVar.K;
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
                    canvas.drawBitmap(bitmap, bafVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(bafVar.G, bafVar.H, this.bitmapPaint);
                ArrayList arrayList = bafVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < bafVar.k.size()) {
                        aaf aafVar = (aaf) bafVar.k.get(i2);
                        if (aafVar == null || (bafVar2 = aafVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, bafVar2, bafVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(baf bafVar) {
            float f;
            int i = (int) (bafVar.f * this.W);
            bafVar.Y = i;
            int i2 = (int) (bafVar.g * this.H);
            bafVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                bafVar.Z = i2;
                bafVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                bafVar.Y = i;
                bafVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = bafVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    bafVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(bafVar.j, null, null, null, 0, null);
                    bafVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    bafVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                bafVar.L = false;
                rn rnVar = new rn(new File(bafVar.j), true, 0L, 0, null, null, null, 0L, b6f.w0, true, 512, 512, null, 0, true);
                bafVar.K = rnVar;
                bafVar.F = rnVar.d[5] / this.fps;
                bafVar.E = 1.0f;
                rnVar.r(true);
            } else {
                String str = bafVar.j;
                if (!TextUtils.isEmpty(bafVar.t) && (bafVar.b & 16) != 0) {
                    str = bafVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (bafVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                bafVar.G = decodeFile;
                if (bafVar.a == 2 && decodeFile != null) {
                    bafVar.s = nm.M(12.0f) / Math.min(bafVar.q, bafVar.r);
                    Pair P0 = nm.P0(bafVar.j);
                    bafVar.e = (float) (bafVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                    if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                        float f2 = bafVar.c;
                        float f3 = bafVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = bafVar.d;
                        float f6 = bafVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        bafVar.f = f11;
                        bafVar.g = f10;
                        bafVar.c = f4 - (f11 / 2.0f);
                        bafVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(bafVar, bafVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / bafVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = bafVar.g;
                        float f13 = f12 / width;
                        bafVar.d = mq1.x(f12, f13, 2.0f, bafVar.d);
                        bafVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = bafVar.f;
                        float f15 = width * f14;
                        bafVar.c = mq1.x(f14, f15, 2.0f, bafVar.c);
                        bafVar.f = f15;
                    }
                }
            }
            setupMatrix(bafVar);
        }

        private void initTextEntity(final baf bafVar) {
            int i;
            int i2;
            int i3;
            kz3[] kz3VarArr;
            Typeface b;
            final ay3 ay3Var = new ay3(org.telegram.messenger.a.b);
            ay3Var.getPaint().setAntiAlias(true);
            ay3Var.K = false;
            ay3Var.setBackgroundColor(0);
            ay3Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
            p48 p48Var = bafVar.n;
            if (p48Var != null && (b = p48Var.b()) != null) {
                ay3Var.setTypeface(b);
            }
            ay3Var.setTextSize(0, bafVar.m);
            SpannableString spannableString = new SpannableString(bafVar.j);
            ArrayList arrayList = bafVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final aaf aafVar = (aaf) arrayList.get(i4);
                if (aafVar.a != null) {
                    baf bafVar2 = new baf();
                    aafVar.b = bafVar2;
                    bafVar2.j = aafVar.a;
                    bafVar2.b = aafVar.c;
                    nn nnVar = new nn(0L, 1.0f, ay3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            baf bafVar3 = bafVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (ay3Var.getPaddingLeft() + f)) / bafVar3.q) * bafVar3.f) + bafVar.c;
                            float f2 = bafVar3.d;
                            baf bafVar4 = bafVar;
                            float f3 = bafVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (ay3Var.getPaddingTop() + i8)) / bafVar4.r) * f3) + f2;
                            if (bafVar4.e != 0.0f) {
                                float f4 = (bafVar4.f / 2.0f) + bafVar4.c;
                                float f5 = (f3 / 2.0f) + bafVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-bafVar.e) * d) - (Math.sin(-bafVar.e) * d2))) + f4;
                                paddingTop = (((float) vs8.d(-bafVar.e, d2, Math.sin(-bafVar.e) * d)) * f6) + f5;
                            }
                            baf bafVar5 = aafVar.b;
                            float f7 = this.measuredSize;
                            baf bafVar6 = bafVar;
                            float f8 = (f7 / bafVar6.q) * bafVar6.f;
                            bafVar5.f = f8;
                            float f9 = (f7 / bafVar6.r) * bafVar6.g;
                            bafVar5.g = f9;
                            bafVar5.c = paddingLeft - (f8 / 2.0f);
                            bafVar5.d = paddingTop - (f9 / 2.0f);
                            bafVar5.e = bafVar6.e;
                            if (bafVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(bafVar5);
                            }
                        }
                    };
                    int i6 = aafVar.offset;
                    spannableString.setSpan(nnVar, i6, aafVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = nz3.m(spannableString, ay3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (kz3VarArr = (kz3[]) ((Spanned) m).getSpans(0, m.length(), kz3.class)) != null) {
                for (kz3 kz3Var : kz3VarArr) {
                    kz3Var.b = 0.85f;
                }
            }
            ay3Var.setText(m);
            ay3Var.setTextColor(bafVar.l);
            int i7 = bafVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            ay3Var.setGravity(i);
            int i8 = bafVar.p;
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
            ay3Var.setTextAlignment(i2);
            ay3Var.setHorizontallyScrolling(false);
            ay3Var.setImeOptions(268435456);
            ay3Var.setFocusableInTouchMode(true);
            ay3Var.setInputType(ay3Var.getInputType() | 16384);
            setBreakStrategy(ay3Var);
            byte b2 = bafVar.b;
            int i9 = -1;
            if (b2 == 0) {
                ay3Var.setFrameColor(bafVar.l);
                if (nm.B(bafVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                ay3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (nm.B(bafVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                ay3Var.setFrameColor(i3);
                ay3Var.setTextColor(bafVar.l);
            } else if (b2 == 2) {
                if (nm.B(bafVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                ay3Var.setFrameColor(i9);
                ay3Var.setTextColor(bafVar.l);
            } else if (b2 == 3) {
                ay3Var.setFrameColor(0);
                ay3Var.setTextColor(bafVar.l);
            }
            ay3Var.measure(View.MeasureSpec.makeMeasureSpec(bafVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(bafVar.r, 1073741824));
            ay3Var.layout(0, 0, bafVar.q, bafVar.r);
            bafVar.G = Bitmap.createBitmap(bafVar.q, bafVar.r, Bitmap.Config.ARGB_8888);
            ay3Var.draw(new Canvas(bafVar.G));
            setupMatrix(bafVar);
        }

        private void setupMatrix(baf bafVar) {
            rn rnVar;
            Matrix matrix = new Matrix();
            bafVar.H = matrix;
            Bitmap bitmap = bafVar.G;
            if (bitmap == null && (rnVar = bafVar.K) != null) {
                on onVar = rnVar.w;
                bitmap = onVar != null ? onVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (bafVar.a != 1 && (bafVar.b & 2) != 0) {
                bafVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            bafVar.H.postScale(bafVar.f * this.W, bafVar.g * this.H);
            bafVar.H.postTranslate(bafVar.c * this.W, bafVar.d * this.H);
            bafVar.H.postRotate((float) (((-bafVar.e) / 3.141592653589793d) * 180.0d), ((bafVar.f / 2.0f) + bafVar.c) * this.W, ((bafVar.g / 2.0f) + bafVar.d) * this.H);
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
                baf bafVar = this.mediaEntities.get(i2);
                drawEntity(canvas, bafVar, bafVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(ay3 ay3Var) {
            ay3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
