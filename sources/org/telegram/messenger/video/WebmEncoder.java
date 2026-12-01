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
        private final ArrayList<njc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<njc> arrayList = new ArrayList<>();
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
                njc njcVar = this.mediaEntities.get(i3);
                byte b = njcVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(njcVar);
                    }
                } else {
                    initStickerEntity(njcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(njc njcVar, Bitmap bitmap, int i) {
            if (bitmap != null && njcVar != null) {
                if (njcVar.s != 0.0f || i != 0) {
                    if (njcVar.M == null) {
                        njcVar.M = new Canvas(bitmap);
                    }
                    if (njcVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * njcVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        njcVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        njcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, njc njcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            njc njcVar2;
            km kmVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = njcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = njcVar.G;
                if (bitmap2 != null && njcVar.Y > 0 && njcVar.Z > 0) {
                    rLottieNative.c((int) njcVar.E, bitmap2, true);
                    Bitmap bitmap3 = njcVar.G;
                    if ((njcVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(njcVar, bitmap3, i);
                    canvas.drawBitmap(njcVar.G, njcVar.H, this.bitmapPaint);
                    float f = njcVar.E + njcVar.F;
                    njcVar.E = f;
                    if (f >= njcVar.D.a[0]) {
                        njcVar.E = 0.0f;
                    }
                }
            } else if (njcVar.K != null) {
                float f2 = njcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + njcVar.F;
                njcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    kmVar = njcVar.K;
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
                    canvas.drawBitmap(bitmap, njcVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(njcVar.G, njcVar.H, this.bitmapPaint);
                ArrayList arrayList = njcVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < njcVar.k.size()) {
                        mjc mjcVar = (mjc) njcVar.k.get(i2);
                        if (mjcVar == null || (njcVar2 = mjcVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, njcVar2, njcVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(njc njcVar) {
            float f;
            int i = (int) (njcVar.f * this.W);
            njcVar.Y = i;
            int i2 = (int) (njcVar.g * this.H);
            njcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                njcVar.Z = i2;
                njcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                njcVar.Y = i;
                njcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = njcVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    njcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(njcVar.j, null, null, null, 0, null);
                    njcVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    njcVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                njcVar.L = false;
                km kmVar = new km(new File(njcVar.j), true, 0L, 0, null, null, null, 0L, yfc.t0, true, 512, 512, null, 0, true);
                njcVar.K = kmVar;
                njcVar.F = kmVar.d[5] / this.fps;
                njcVar.E = 1.0f;
                kmVar.r(true);
            } else {
                String str = njcVar.j;
                if (!TextUtils.isEmpty(njcVar.t) && (njcVar.b & 16) != 0) {
                    str = njcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (njcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                njcVar.G = decodeFile;
                if (njcVar.a == 2 && decodeFile != null) {
                    njcVar.s = gl.M(12.0f) / Math.min(njcVar.q, njcVar.r);
                    Pair O0 = gl.O0(njcVar.j);
                    njcVar.e = (float) (njcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = njcVar.c;
                        float f3 = njcVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = njcVar.d;
                        float f6 = njcVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        njcVar.f = f11;
                        njcVar.g = f10;
                        njcVar.c = f4 - (f11 / 2.0f);
                        njcVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(njcVar, njcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / njcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = njcVar.g;
                        float f13 = f12 / width;
                        njcVar.d = pp1.z(f12, f13, 2.0f, njcVar.d);
                        njcVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = njcVar.f;
                        float f15 = width * f14;
                        njcVar.c = pp1.z(f14, f15, 2.0f, njcVar.c);
                        njcVar.f = f15;
                    }
                }
            }
            setupMatrix(njcVar);
        }

        private void initTextEntity(final njc njcVar) {
            int i;
            int i2;
            int i3;
            vw3[] vw3VarArr;
            Typeface b;
            final uv3 uv3Var = new uv3(org.telegram.messenger.a.b);
            uv3Var.getPaint().setAntiAlias(true);
            uv3Var.H = false;
            uv3Var.setBackgroundColor(0);
            uv3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
            a08 a08Var = njcVar.n;
            if (a08Var != null && (b = a08Var.b()) != null) {
                uv3Var.setTypeface(b);
            }
            uv3Var.setTextSize(0, njcVar.m);
            SpannableString spannableString = new SpannableString(njcVar.j);
            ArrayList arrayList = njcVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final mjc mjcVar = (mjc) arrayList.get(i4);
                if (mjcVar.a != null) {
                    njc njcVar2 = new njc();
                    mjcVar.b = njcVar2;
                    njcVar2.j = mjcVar.a;
                    njcVar2.b = mjcVar.c;
                    gm gmVar = new gm(0L, 1.0f, uv3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            njc njcVar3 = njcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (uv3Var.getPaddingLeft() + f)) / njcVar3.q) * njcVar3.f) + njcVar.c;
                            float f2 = njcVar3.d;
                            njc njcVar4 = njcVar;
                            float f3 = njcVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (uv3Var.getPaddingTop() + i8)) / njcVar4.r) * f3) + f2;
                            if (njcVar4.e != 0.0f) {
                                float f4 = (njcVar4.f / 2.0f) + njcVar4.c;
                                float f5 = (f3 / 2.0f) + njcVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-njcVar.e) * d) - (Math.sin(-njcVar.e) * d2))) + f4;
                                paddingTop = (((float) vo8.d(-njcVar.e, d2, Math.sin(-njcVar.e) * d)) * f6) + f5;
                            }
                            njc njcVar5 = mjcVar.b;
                            float f7 = this.measuredSize;
                            njc njcVar6 = njcVar;
                            float f8 = (f7 / njcVar6.q) * njcVar6.f;
                            njcVar5.f = f8;
                            float f9 = (f7 / njcVar6.r) * njcVar6.g;
                            njcVar5.g = f9;
                            njcVar5.c = paddingLeft - (f8 / 2.0f);
                            njcVar5.d = paddingTop - (f9 / 2.0f);
                            njcVar5.e = njcVar6.e;
                            if (njcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(njcVar5);
                            }
                        }
                    };
                    int i6 = mjcVar.offset;
                    spannableString.setSpan(gmVar, i6, mjcVar.length + i6, 33);
                }
                i4 = i5;
            }
            CharSequence m = yw3.m(spannableString, uv3Var.getPaint().getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (vw3VarArr = (vw3[]) ((Spanned) m).getSpans(0, m.length(), vw3.class)) != null) {
                for (vw3 vw3Var : vw3VarArr) {
                    vw3Var.b = 0.85f;
                }
            }
            uv3Var.setText(m);
            uv3Var.setTextColor(njcVar.l);
            int i7 = njcVar.p;
            if (i7 != 1) {
                if (i7 != 2) {
                    i = 19;
                } else {
                    i = 21;
                }
            } else {
                i = 17;
            }
            uv3Var.setGravity(i);
            int i8 = njcVar.p;
            if (i8 != 1) {
                boolean z = ue6.a0;
                if (i8 == 2 ? z : !z) {
                    i2 = 2;
                } else {
                    i2 = 3;
                }
            } else {
                i2 = 4;
            }
            uv3Var.setTextAlignment(i2);
            uv3Var.setHorizontallyScrolling(false);
            uv3Var.setImeOptions(268435456);
            uv3Var.setFocusableInTouchMode(true);
            uv3Var.setInputType(uv3Var.getInputType() | 16384);
            setBreakStrategy(uv3Var);
            byte b2 = njcVar.b;
            int i9 = -1;
            if (b2 == 0) {
                uv3Var.setFrameColor(njcVar.l);
                if (gl.B(njcVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                uv3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (gl.B(njcVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                uv3Var.setFrameColor(i3);
                uv3Var.setTextColor(njcVar.l);
            } else if (b2 == 2) {
                if (gl.B(njcVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                uv3Var.setFrameColor(i9);
                uv3Var.setTextColor(njcVar.l);
            } else if (b2 == 3) {
                uv3Var.setFrameColor(0);
                uv3Var.setTextColor(njcVar.l);
            }
            uv3Var.measure(View.MeasureSpec.makeMeasureSpec(njcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(njcVar.r, 1073741824));
            uv3Var.layout(0, 0, njcVar.q, njcVar.r);
            njcVar.G = Bitmap.createBitmap(njcVar.q, njcVar.r, Bitmap.Config.ARGB_8888);
            uv3Var.draw(new Canvas(njcVar.G));
            setupMatrix(njcVar);
        }

        private void setupMatrix(njc njcVar) {
            km kmVar;
            Matrix matrix = new Matrix();
            njcVar.H = matrix;
            Bitmap bitmap = njcVar.G;
            if (bitmap == null && (kmVar = njcVar.K) != null) {
                hm hmVar = kmVar.w;
                bitmap = hmVar != null ? hmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (njcVar.a != 1 && (njcVar.b & 2) != 0) {
                njcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            njcVar.H.postScale(njcVar.f * this.W, njcVar.g * this.H);
            njcVar.H.postTranslate(njcVar.c * this.W, njcVar.d * this.H);
            njcVar.H.postRotate((float) (((-njcVar.e) / 3.141592653589793d) * 180.0d), ((njcVar.f / 2.0f) + njcVar.c) * this.W, ((njcVar.g / 2.0f) + njcVar.d) * this.H);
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
                njc njcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, njcVar, njcVar.l, j);
            }
            canvas.restore();
        }

        public void setBreakStrategy(uv3 uv3Var) {
            uv3Var.setBreakStrategy(0);
        }
    }

    public static boolean convert(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.WebmEncoder.convert(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, int):boolean");
    }

    private static native long createEncoder(String str, int i, int i2, int i3, long j);

    public static native void stop(long j);

    private static native boolean writeFrame(long j, ByteBuffer byteBuffer, int i, int i2);
}
