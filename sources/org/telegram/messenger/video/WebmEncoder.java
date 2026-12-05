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
        private final ArrayList<cmc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<cmc> arrayList = new ArrayList<>();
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
                cmc cmcVar = this.mediaEntities.get(i3);
                byte b = cmcVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(cmcVar);
                    }
                } else {
                    initStickerEntity(cmcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(cmc cmcVar, Bitmap bitmap, int i) {
            if (bitmap != null && cmcVar != null) {
                if (cmcVar.s != 0.0f || i != 0) {
                    if (cmcVar.M == null) {
                        cmcVar.M = new Canvas(bitmap);
                    }
                    if (cmcVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * cmcVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        cmcVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        cmcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, cmc cmcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            cmc cmcVar2;
            tm tmVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = cmcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = cmcVar.G;
                if (bitmap2 != null && cmcVar.Y > 0 && cmcVar.Z > 0) {
                    rLottieNative.c((int) cmcVar.E, bitmap2, true);
                    Bitmap bitmap3 = cmcVar.G;
                    if ((cmcVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(cmcVar, bitmap3, i);
                    canvas.drawBitmap(cmcVar.G, cmcVar.H, this.bitmapPaint);
                    float f = cmcVar.E + cmcVar.F;
                    cmcVar.E = f;
                    if (f >= cmcVar.D.a[0]) {
                        cmcVar.E = 0.0f;
                    }
                }
            } else if (cmcVar.K != null) {
                float f2 = cmcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + cmcVar.F;
                cmcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    tmVar = cmcVar.K;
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
                    canvas.drawBitmap(bitmap, cmcVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(cmcVar.G, cmcVar.H, this.bitmapPaint);
                ArrayList arrayList = cmcVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < cmcVar.k.size()) {
                        bmc bmcVar = (bmc) cmcVar.k.get(i2);
                        if (bmcVar == null || (cmcVar2 = bmcVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, cmcVar2, cmcVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(cmc cmcVar) {
            float f;
            int i = (int) (cmcVar.f * this.W);
            cmcVar.Y = i;
            int i2 = (int) (cmcVar.g * this.H);
            cmcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                cmcVar.Z = i2;
                cmcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                cmcVar.Y = i;
                cmcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = cmcVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    cmcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(cmcVar.j, null, null, null, 0, null);
                    cmcVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    cmcVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                cmcVar.L = false;
                tm tmVar = new tm(new File(cmcVar.j), true, 0L, 0, null, null, null, 0L, nic.t0, true, 512, 512, null, 0, true);
                cmcVar.K = tmVar;
                cmcVar.F = tmVar.d[5] / this.fps;
                cmcVar.E = 1.0f;
                tmVar.r(true);
            } else {
                String str = cmcVar.j;
                if (!TextUtils.isEmpty(cmcVar.t) && (cmcVar.b & 16) != 0) {
                    str = cmcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (cmcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                cmcVar.G = decodeFile;
                if (cmcVar.a == 2 && decodeFile != null) {
                    cmcVar.s = pl.M(12.0f) / Math.min(cmcVar.q, cmcVar.r);
                    Pair O0 = pl.O0(cmcVar.j);
                    cmcVar.e = (float) (cmcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = cmcVar.c;
                        float f3 = cmcVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = cmcVar.d;
                        float f6 = cmcVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        cmcVar.f = f11;
                        cmcVar.g = f10;
                        cmcVar.c = f4 - (f11 / 2.0f);
                        cmcVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(cmcVar, cmcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / cmcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = cmcVar.g;
                        float f13 = f12 / width;
                        cmcVar.d = cq1.y(f12, f13, 2.0f, cmcVar.d);
                        cmcVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = cmcVar.f;
                        float f15 = width * f14;
                        cmcVar.c = cq1.y(f14, f15, 2.0f, cmcVar.c);
                        cmcVar.f = f15;
                    }
                }
            }
            setupMatrix(cmcVar);
        }

        private void initTextEntity(final cmc cmcVar) {
            int i;
            int i2;
            int i3;
            rx3[] rx3VarArr;
            Typeface b;
            final qw3 qw3Var = new qw3(org.telegram.messenger.a.b);
            qw3Var.getPaint().setAntiAlias(true);
            qw3Var.H = false;
            qw3Var.setBackgroundColor(0);
            qw3Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
            b28 b28Var = cmcVar.n;
            if (b28Var != null && (b = b28Var.b()) != null) {
                qw3Var.setTypeface(b);
            }
            qw3Var.setTextSize(0, cmcVar.m);
            SpannableString spannableString = new SpannableString(cmcVar.j);
            ArrayList arrayList = cmcVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final bmc bmcVar = (bmc) arrayList.get(i4);
                if (bmcVar.a != null) {
                    cmc cmcVar2 = new cmc();
                    bmcVar.b = cmcVar2;
                    cmcVar2.j = bmcVar.a;
                    cmcVar2.b = bmcVar.c;
                    pm pmVar = new pm(0L, 1.0f, qw3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            cmc cmcVar3 = cmcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (qw3Var.getPaddingLeft() + f)) / cmcVar3.q) * cmcVar3.f) + cmcVar.c;
                            float f2 = cmcVar3.d;
                            cmc cmcVar4 = cmcVar;
                            float f3 = cmcVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (qw3Var.getPaddingTop() + i8)) / cmcVar4.r) * f3) + f2;
                            if (cmcVar4.e != 0.0f) {
                                float f4 = (cmcVar4.f / 2.0f) + cmcVar4.c;
                                float f5 = (f3 / 2.0f) + cmcVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-cmcVar.e) * d) - (Math.sin(-cmcVar.e) * d2))) + f4;
                                paddingTop = (((float) xq8.d(-cmcVar.e, d2, Math.sin(-cmcVar.e) * d)) * f6) + f5;
                            }
                            cmc cmcVar5 = bmcVar.b;
                            float f7 = this.measuredSize;
                            cmc cmcVar6 = cmcVar;
                            float f8 = (f7 / cmcVar6.q) * cmcVar6.f;
                            cmcVar5.f = f8;
                            float f9 = (f7 / cmcVar6.r) * cmcVar6.g;
                            cmcVar5.g = f9;
                            cmcVar5.c = paddingLeft - (f8 / 2.0f);
                            cmcVar5.d = paddingTop - (f9 / 2.0f);
                            cmcVar5.e = cmcVar6.e;
                            if (cmcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(cmcVar5);
                            }
                        }
                    };
                    int i6 = bmcVar.offset;
                    spannableString.setSpan(pmVar, i6, bmcVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = ux3.m(spannableString, qw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (rx3VarArr = (rx3[]) ((Spanned) m).getSpans(0, m.length(), rx3.class)) != null) {
                for (rx3 rx3Var : rx3VarArr) {
                    rx3Var.b = 0.85f;
                }
            }
            qw3Var.setText(m);
            qw3Var.setTextColor(cmcVar.l);
            int i7 = cmcVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            qw3Var.setGravity(i);
            int i8 = cmcVar.p;
            if (i8 != 1) {
                boolean z = ag6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            qw3Var.setTextAlignment(i2);
            qw3Var.setHorizontallyScrolling(false);
            qw3Var.setImeOptions(268435456);
            qw3Var.setFocusableInTouchMode(true);
            qw3Var.setInputType(qw3Var.getInputType() | 16384);
            setBreakStrategy(qw3Var);
            byte b2 = cmcVar.b;
            int i9 = -1;
            if (b2 == 0) {
                qw3Var.setFrameColor(cmcVar.l);
                if (pl.B(cmcVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                qw3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (pl.B(cmcVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                qw3Var.setFrameColor(i3);
                qw3Var.setTextColor(cmcVar.l);
            } else if (b2 == 2) {
                if (pl.B(cmcVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                qw3Var.setFrameColor(i9);
                qw3Var.setTextColor(cmcVar.l);
            } else if (b2 == 3) {
                qw3Var.setFrameColor(0);
                qw3Var.setTextColor(cmcVar.l);
            }
            qw3Var.measure(View.MeasureSpec.makeMeasureSpec(cmcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(cmcVar.r, 1073741824));
            qw3Var.layout(0, 0, cmcVar.q, cmcVar.r);
            cmcVar.G = Bitmap.createBitmap(cmcVar.q, cmcVar.r, Bitmap.Config.ARGB_8888);
            qw3Var.draw(new Canvas(cmcVar.G));
            setupMatrix(cmcVar);
        }

        private void setupMatrix(cmc cmcVar) {
            tm tmVar;
            Matrix matrix = new Matrix();
            cmcVar.H = matrix;
            Bitmap bitmap = cmcVar.G;
            if (bitmap == null && (tmVar = cmcVar.K) != null) {
                qm qmVar = tmVar.w;
                bitmap = qmVar != null ? qmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (cmcVar.a != 1 && (cmcVar.b & 2) != 0) {
                cmcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            cmcVar.H.postScale(cmcVar.f * this.W, cmcVar.g * this.H);
            cmcVar.H.postTranslate(cmcVar.c * this.W, cmcVar.d * this.H);
            cmcVar.H.postRotate((float) (((-cmcVar.e) / 3.141592653589793d) * 180.0d), ((cmcVar.f / 2.0f) + cmcVar.c) * this.W, ((cmcVar.g / 2.0f) + cmcVar.d) * this.H);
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
                cmc cmcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, cmcVar, cmcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(qw3 qw3Var) {
            qw3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
