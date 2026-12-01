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
        private final ArrayList<qjc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<qjc> arrayList = new ArrayList<>();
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
                qjc qjcVar = this.mediaEntities.get(i3);
                byte b = qjcVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(qjcVar);
                    }
                } else {
                    initStickerEntity(qjcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(qjc qjcVar, Bitmap bitmap, int i) {
            if (bitmap != null && qjcVar != null) {
                if (qjcVar.s != 0.0f || i != 0) {
                    if (qjcVar.M == null) {
                        qjcVar.M = new Canvas(bitmap);
                    }
                    if (qjcVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * qjcVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        qjcVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        qjcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, qjc qjcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            qjc qjcVar2;
            km kmVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = qjcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = qjcVar.G;
                if (bitmap2 != null && qjcVar.Y > 0 && qjcVar.Z > 0) {
                    rLottieNative.c((int) qjcVar.E, bitmap2, true);
                    Bitmap bitmap3 = qjcVar.G;
                    if ((qjcVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(qjcVar, bitmap3, i);
                    canvas.drawBitmap(qjcVar.G, qjcVar.H, this.bitmapPaint);
                    float f = qjcVar.E + qjcVar.F;
                    qjcVar.E = f;
                    if (f >= qjcVar.D.a[0]) {
                        qjcVar.E = 0.0f;
                    }
                }
            } else if (qjcVar.K != null) {
                float f2 = qjcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + qjcVar.F;
                qjcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    kmVar = qjcVar.K;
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
                    canvas.drawBitmap(bitmap, qjcVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(qjcVar.G, qjcVar.H, this.bitmapPaint);
                ArrayList arrayList = qjcVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < qjcVar.k.size()) {
                        pjc pjcVar = (pjc) qjcVar.k.get(i2);
                        if (pjcVar == null || (qjcVar2 = pjcVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, qjcVar2, qjcVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(qjc qjcVar) {
            float f;
            int i = (int) (qjcVar.f * this.W);
            qjcVar.Y = i;
            int i2 = (int) (qjcVar.g * this.H);
            qjcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                qjcVar.Z = i2;
                qjcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                qjcVar.Y = i;
                qjcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = qjcVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    qjcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(qjcVar.j, null, null, null, 0, null);
                    qjcVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    qjcVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                qjcVar.L = false;
                km kmVar = new km(new File(qjcVar.j), true, 0L, 0, null, null, null, 0L, bgc.t0, true, 512, 512, null, 0, true);
                qjcVar.K = kmVar;
                qjcVar.F = kmVar.d[5] / this.fps;
                qjcVar.E = 1.0f;
                kmVar.r(true);
            } else {
                String str = qjcVar.j;
                if (!TextUtils.isEmpty(qjcVar.t) && (qjcVar.b & 16) != 0) {
                    str = qjcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (qjcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                qjcVar.G = decodeFile;
                if (qjcVar.a == 2 && decodeFile != null) {
                    qjcVar.s = gl.M(12.0f) / Math.min(qjcVar.q, qjcVar.r);
                    Pair O0 = gl.O0(qjcVar.j);
                    qjcVar.e = (float) (qjcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = qjcVar.c;
                        float f3 = qjcVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = qjcVar.d;
                        float f6 = qjcVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        qjcVar.f = f11;
                        qjcVar.g = f10;
                        qjcVar.c = f4 - (f11 / 2.0f);
                        qjcVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(qjcVar, qjcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / qjcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = qjcVar.g;
                        float f13 = f12 / width;
                        qjcVar.d = pp1.z(f12, f13, 2.0f, qjcVar.d);
                        qjcVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = qjcVar.f;
                        float f15 = width * f14;
                        qjcVar.c = pp1.z(f14, f15, 2.0f, qjcVar.c);
                        qjcVar.f = f15;
                    }
                }
            }
            setupMatrix(qjcVar);
        }

        private void initTextEntity(final qjc qjcVar) {
            int i;
            int i2;
            int i3;
            ww3[] ww3VarArr;
            Typeface b;
            final vv3 vv3Var = new vv3(org.telegram.messenger.a.b);
            vv3Var.getPaint().setAntiAlias(true);
            vv3Var.H = false;
            vv3Var.setBackgroundColor(0);
            vv3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
            d08 d08Var = qjcVar.n;
            if (d08Var != null && (b = d08Var.b()) != null) {
                vv3Var.setTypeface(b);
            }
            vv3Var.setTextSize(0, qjcVar.m);
            SpannableString spannableString = new SpannableString(qjcVar.j);
            ArrayList arrayList = qjcVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final pjc pjcVar = (pjc) arrayList.get(i4);
                if (pjcVar.a != null) {
                    qjc qjcVar2 = new qjc();
                    pjcVar.b = qjcVar2;
                    qjcVar2.j = pjcVar.a;
                    qjcVar2.b = pjcVar.c;
                    gm gmVar = new gm(0L, 1.0f, vv3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            qjc qjcVar3 = qjcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (vv3Var.getPaddingLeft() + f)) / qjcVar3.q) * qjcVar3.f) + qjcVar.c;
                            float f2 = qjcVar3.d;
                            qjc qjcVar4 = qjcVar;
                            float f3 = qjcVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (vv3Var.getPaddingTop() + i8)) / qjcVar4.r) * f3) + f2;
                            if (qjcVar4.e != 0.0f) {
                                float f4 = (qjcVar4.f / 2.0f) + qjcVar4.c;
                                float f5 = (f3 / 2.0f) + qjcVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-qjcVar.e) * d) - (Math.sin(-qjcVar.e) * d2))) + f4;
                                paddingTop = (((float) yo8.d(-qjcVar.e, d2, Math.sin(-qjcVar.e) * d)) * f6) + f5;
                            }
                            qjc qjcVar5 = pjcVar.b;
                            float f7 = this.measuredSize;
                            qjc qjcVar6 = qjcVar;
                            float f8 = (f7 / qjcVar6.q) * qjcVar6.f;
                            qjcVar5.f = f8;
                            float f9 = (f7 / qjcVar6.r) * qjcVar6.g;
                            qjcVar5.g = f9;
                            qjcVar5.c = paddingLeft - (f8 / 2.0f);
                            qjcVar5.d = paddingTop - (f9 / 2.0f);
                            qjcVar5.e = qjcVar6.e;
                            if (qjcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(qjcVar5);
                            }
                        }
                    };
                    int i6 = pjcVar.offset;
                    spannableString.setSpan(gmVar, i6, pjcVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = zw3.m(spannableString, vv3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ww3VarArr = (ww3[]) ((Spanned) m).getSpans(0, m.length(), ww3.class)) != null) {
                for (ww3 ww3Var : ww3VarArr) {
                    ww3Var.b = 0.85f;
                }
            }
            vv3Var.setText(m);
            vv3Var.setTextColor(qjcVar.l);
            int i7 = qjcVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            vv3Var.setGravity(i);
            int i8 = qjcVar.p;
            if (i8 != 1) {
                boolean z = ve6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            vv3Var.setTextAlignment(i2);
            vv3Var.setHorizontallyScrolling(false);
            vv3Var.setImeOptions(268435456);
            vv3Var.setFocusableInTouchMode(true);
            vv3Var.setInputType(vv3Var.getInputType() | 16384);
            setBreakStrategy(vv3Var);
            byte b2 = qjcVar.b;
            int i9 = -1;
            if (b2 == 0) {
                vv3Var.setFrameColor(qjcVar.l);
                if (gl.B(qjcVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                vv3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (gl.B(qjcVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                vv3Var.setFrameColor(i3);
                vv3Var.setTextColor(qjcVar.l);
            } else if (b2 == 2) {
                if (gl.B(qjcVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                vv3Var.setFrameColor(i9);
                vv3Var.setTextColor(qjcVar.l);
            } else if (b2 == 3) {
                vv3Var.setFrameColor(0);
                vv3Var.setTextColor(qjcVar.l);
            }
            vv3Var.measure(View.MeasureSpec.makeMeasureSpec(qjcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(qjcVar.r, 1073741824));
            vv3Var.layout(0, 0, qjcVar.q, qjcVar.r);
            qjcVar.G = Bitmap.createBitmap(qjcVar.q, qjcVar.r, Bitmap.Config.ARGB_8888);
            vv3Var.draw(new Canvas(qjcVar.G));
            setupMatrix(qjcVar);
        }

        private void setupMatrix(qjc qjcVar) {
            km kmVar;
            Matrix matrix = new Matrix();
            qjcVar.H = matrix;
            Bitmap bitmap = qjcVar.G;
            if (bitmap == null && (kmVar = qjcVar.K) != null) {
                hm hmVar = kmVar.w;
                bitmap = hmVar != null ? hmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (qjcVar.a != 1 && (qjcVar.b & 2) != 0) {
                qjcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            qjcVar.H.postScale(qjcVar.f * this.W, qjcVar.g * this.H);
            qjcVar.H.postTranslate(qjcVar.c * this.W, qjcVar.d * this.H);
            qjcVar.H.postRotate((float) (((-qjcVar.e) / 3.141592653589793d) * 180.0d), ((qjcVar.f / 2.0f) + qjcVar.c) * this.W, ((qjcVar.g / 2.0f) + qjcVar.d) * this.H);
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
                qjc qjcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, qjcVar, qjcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(vv3 vv3Var) {
            vv3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
