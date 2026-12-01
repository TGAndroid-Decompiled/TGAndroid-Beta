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
        private final ArrayList<tjc> mediaEntities;
        Path path;
        private final Bitmap photo;
        Paint textColorPaint;
        Paint xRefPaint;

        public FrameDrawer(MediaCodecVideoConvertor.ConvertVideoParams convertVideoParams) {
            ArrayList<tjc> arrayList = new ArrayList<>();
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
                tjc tjcVar = this.mediaEntities.get(i3);
                byte b = tjcVar.a;
                if (b != 0 && b != 2 && b != 5) {
                    if (b == 1) {
                        initTextEntity(tjcVar);
                    }
                } else {
                    initStickerEntity(tjcVar);
                }
            }
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }

        private void applyRoundRadius(tjc tjcVar, Bitmap bitmap, int i) {
            if (bitmap != null && tjcVar != null) {
                if (tjcVar.s != 0.0f || i != 0) {
                    if (tjcVar.M == null) {
                        tjcVar.M = new Canvas(bitmap);
                    }
                    if (tjcVar.s != 0.0f) {
                        if (this.path == null) {
                            this.path = new Path();
                        }
                        if (this.xRefPaint == null) {
                            Paint paint = new Paint(1);
                            this.xRefPaint = paint;
                            paint.setColor(-16777216);
                            this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * tjcVar.s;
                        this.path.rewind();
                        this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                        this.path.toggleInverseFillType();
                        tjcVar.M.drawPath(this.path, this.xRefPaint);
                    }
                    if (i != 0) {
                        if (this.textColorPaint == null) {
                            Paint paint2 = new Paint(1);
                            this.textColorPaint = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                        }
                        this.textColorPaint.setColor(i);
                        tjcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
                    }
                }
            }
        }

        private void drawEntity(Canvas canvas, tjc tjcVar, int i, long j) {
            FrameDrawer frameDrawer;
            Canvas canvas2;
            long j2;
            tjc tjcVar2;
            km kmVar;
            Bitmap bitmap;
            RLottieNative rLottieNative = tjcVar.D;
            int i2 = 0;
            if (rLottieNative != null) {
                Bitmap bitmap2 = tjcVar.G;
                if (bitmap2 != null && tjcVar.Y > 0 && tjcVar.Z > 0) {
                    rLottieNative.c((int) tjcVar.E, bitmap2, true);
                    Bitmap bitmap3 = tjcVar.G;
                    if ((tjcVar.b & 8) == 0) {
                        i = 0;
                    }
                    applyRoundRadius(tjcVar, bitmap3, i);
                    canvas.drawBitmap(tjcVar.G, tjcVar.H, this.bitmapPaint);
                    float f = tjcVar.E + tjcVar.F;
                    tjcVar.E = f;
                    if (f >= tjcVar.D.a[0]) {
                        tjcVar.E = 0.0f;
                    }
                }
            } else if (tjcVar.K != null) {
                float f2 = tjcVar.E;
                int i3 = (int) f2;
                float f3 = f2 + tjcVar.F;
                tjcVar.E = f3;
                int i4 = (int) f3;
                while (true) {
                    kmVar = tjcVar.K;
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
                    canvas.drawBitmap(bitmap, tjcVar.H, this.bitmapPaint);
                }
            } else {
                canvas.drawBitmap(tjcVar.G, tjcVar.H, this.bitmapPaint);
                ArrayList arrayList = tjcVar.k;
                if (arrayList != null && !arrayList.isEmpty()) {
                    while (i2 < tjcVar.k.size()) {
                        sjc sjcVar = (sjc) tjcVar.k.get(i2);
                        if (sjcVar == null || (tjcVar2 = sjcVar.b) == null) {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                        } else {
                            frameDrawer = this;
                            canvas2 = canvas;
                            j2 = j;
                            frameDrawer.drawEntity(canvas2, tjcVar2, tjcVar.l, j2);
                        }
                        i2++;
                        this = frameDrawer;
                        canvas = canvas2;
                        j = j2;
                    }
                }
            }
        }

        public void initStickerEntity(tjc tjcVar) {
            float f;
            int i = (int) (tjcVar.f * this.W);
            tjcVar.Y = i;
            int i2 = (int) (tjcVar.g * this.H);
            tjcVar.Z = i2;
            int i3 = 512;
            if (i > 512) {
                i2 = (int) ((i2 / i) * 512.0f);
                tjcVar.Z = i2;
                tjcVar.Y = 512;
                i = 512;
            }
            if (i2 > 512) {
                i = (int) ((i / i2) * 512.0f);
                tjcVar.Y = i;
                tjcVar.Z = 512;
            } else {
                i3 = i2;
            }
            byte b = tjcVar.b;
            if ((b & 1) != 0) {
                if (i > 0 && i3 > 0) {
                    tjcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    RLottieNative a = RLottieNative.a(tjcVar.j, null, null, null, 0, null);
                    tjcVar.D = a;
                    if (a != null) {
                        f = a.a[1] / this.fps;
                    } else {
                        f = 0.0f;
                    }
                    tjcVar.F = f;
                } else {
                    return;
                }
            } else if ((b & 4) != 0) {
                tjcVar.L = false;
                km kmVar = new km(new File(tjcVar.j), true, 0L, 0, null, null, null, 0L, dgc.t0, true, 512, 512, null, 0, true);
                tjcVar.K = kmVar;
                tjcVar.F = kmVar.d[5] / this.fps;
                tjcVar.E = 1.0f;
                kmVar.r(true);
            } else {
                String str = tjcVar.j;
                if (!TextUtils.isEmpty(tjcVar.t) && (tjcVar.b & 16) != 0) {
                    str = tjcVar.t;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (tjcVar.a == 2) {
                    options.inMutable = true;
                }
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                tjcVar.G = decodeFile;
                if (tjcVar.a == 2 && decodeFile != null) {
                    tjcVar.s = gl.M(12.0f) / Math.min(tjcVar.q, tjcVar.r);
                    Pair O0 = gl.O0(tjcVar.j);
                    tjcVar.e = (float) (tjcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                    if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                        float f2 = tjcVar.c;
                        float f3 = tjcVar.f;
                        float f4 = (f3 / 2.0f) + f2;
                        float f5 = tjcVar.d;
                        float f6 = tjcVar.g;
                        float f7 = (f6 / 2.0f) + f5;
                        float f8 = this.W;
                        float f9 = this.H;
                        float f10 = (f3 * f8) / f9;
                        float f11 = (f6 * f9) / f8;
                        tjcVar.f = f11;
                        tjcVar.g = f10;
                        tjcVar.c = f4 - (f11 / 2.0f);
                        tjcVar.d = f7 - (f10 / 2.0f);
                    }
                    applyRoundRadius(tjcVar, tjcVar.G, 0);
                } else if (decodeFile != null) {
                    float width = decodeFile.getWidth() / tjcVar.G.getHeight();
                    if (width > 1.0f) {
                        float f12 = tjcVar.g;
                        float f13 = f12 / width;
                        tjcVar.d = pp1.z(f12, f13, 2.0f, tjcVar.d);
                        tjcVar.g = f13;
                    } else if (width < 1.0f) {
                        float f14 = tjcVar.f;
                        float f15 = width * f14;
                        tjcVar.c = pp1.z(f14, f15, 2.0f, tjcVar.c);
                        tjcVar.f = f15;
                    }
                }
            }
            setupMatrix(tjcVar);
        }

        private void initTextEntity(final tjc tjcVar) {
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
            e08 e08Var = tjcVar.n;
            if (e08Var != null && (b = e08Var.b()) != null) {
                uv3Var.setTypeface(b);
            }
            uv3Var.setTextSize(0, tjcVar.m);
            SpannableString spannableString = new SpannableString(tjcVar.j);
            ArrayList arrayList = tjcVar.k;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                final sjc sjcVar = (sjc) arrayList.get(i4);
                if (sjcVar.a != null) {
                    tjc tjcVar2 = new tjc();
                    sjcVar.b = tjcVar2;
                    tjcVar2.j = sjcVar.a;
                    tjcVar2.b = sjcVar.c;
                    gm gmVar = new gm(0L, 1.0f, uv3Var.getPaint().getFontMetricsInt()) {
                        @Override
                        public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                            super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                            tjc tjcVar3 = tjcVar;
                            float paddingLeft = ((((this.measuredSize / 2.0f) + (uv3Var.getPaddingLeft() + f)) / tjcVar3.q) * tjcVar3.f) + tjcVar.c;
                            float f2 = tjcVar3.d;
                            tjc tjcVar4 = tjcVar;
                            float f3 = tjcVar4.g;
                            float paddingTop = (((((i10 - i8) / 2.0f) + (uv3Var.getPaddingTop() + i8)) / tjcVar4.r) * f3) + f2;
                            if (tjcVar4.e != 0.0f) {
                                float f4 = (tjcVar4.f / 2.0f) + tjcVar4.c;
                                float f5 = (f3 / 2.0f) + tjcVar4.d;
                                float f6 = FrameDrawer.this.W / FrameDrawer.this.H;
                                double d = paddingLeft - f4;
                                double d2 = (paddingTop - f5) / f6;
                                paddingLeft = ((float) ((Math.cos(-tjcVar.e) * d) - (Math.sin(-tjcVar.e) * d2))) + f4;
                                paddingTop = (((float) zo8.d(-tjcVar.e, d2, Math.sin(-tjcVar.e) * d)) * f6) + f5;
                            }
                            tjc tjcVar5 = sjcVar.b;
                            float f7 = this.measuredSize;
                            tjc tjcVar6 = tjcVar;
                            float f8 = (f7 / tjcVar6.q) * tjcVar6.f;
                            tjcVar5.f = f8;
                            float f9 = (f7 / tjcVar6.r) * tjcVar6.g;
                            tjcVar5.g = f9;
                            tjcVar5.c = paddingLeft - (f8 / 2.0f);
                            tjcVar5.d = paddingTop - (f9 / 2.0f);
                            tjcVar5.e = tjcVar6.e;
                            if (tjcVar5.G == null) {
                                FrameDrawer.this.initStickerEntity(tjcVar5);
                            }
                        }
                    };
                    int i6 = sjcVar.offset;
                    spannableString.setSpan(gmVar, i6, sjcVar.length + i6, 33);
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
            uv3Var.setTextColor(tjcVar.l);
            int i7 = tjcVar.p;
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
            int i8 = tjcVar.p;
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
            byte b2 = tjcVar.b;
            int i9 = -1;
            if (b2 == 0) {
                uv3Var.setFrameColor(tjcVar.l);
                if (gl.B(tjcVar.l) >= 0.721f) {
                    i9 = -16777216;
                }
                uv3Var.setTextColor(i9);
            } else if (b2 == 1) {
                if (gl.B(tjcVar.l) >= 0.25f) {
                    i3 = -1728053248;
                } else {
                    i3 = -1711276033;
                }
                uv3Var.setFrameColor(i3);
                uv3Var.setTextColor(tjcVar.l);
            } else if (b2 == 2) {
                if (gl.B(tjcVar.l) >= 0.25f) {
                    i9 = -16777216;
                }
                uv3Var.setFrameColor(i9);
                uv3Var.setTextColor(tjcVar.l);
            } else if (b2 == 3) {
                uv3Var.setFrameColor(0);
                uv3Var.setTextColor(tjcVar.l);
            }
            uv3Var.measure(View.MeasureSpec.makeMeasureSpec(tjcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(tjcVar.r, 1073741824));
            uv3Var.layout(0, 0, tjcVar.q, tjcVar.r);
            tjcVar.G = Bitmap.createBitmap(tjcVar.q, tjcVar.r, Bitmap.Config.ARGB_8888);
            uv3Var.draw(new Canvas(tjcVar.G));
            setupMatrix(tjcVar);
        }

        private void setupMatrix(tjc tjcVar) {
            km kmVar;
            Matrix matrix = new Matrix();
            tjcVar.H = matrix;
            Bitmap bitmap = tjcVar.G;
            if (bitmap == null && (kmVar = tjcVar.K) != null) {
                hm hmVar = kmVar.w;
                bitmap = hmVar != null ? hmVar.b : null;
            }
            if (bitmap != null) {
                matrix.postScale(1.0f / bitmap.getWidth(), 1.0f / bitmap.getHeight());
            }
            if (tjcVar.a != 1 && (tjcVar.b & 2) != 0) {
                tjcVar.H.postScale(-1.0f, 1.0f, 0.5f, 0.5f);
            }
            tjcVar.H.postScale(tjcVar.f * this.W, tjcVar.g * this.H);
            tjcVar.H.postTranslate(tjcVar.c * this.W, tjcVar.d * this.H);
            tjcVar.H.postRotate((float) (((-tjcVar.e) / 3.141592653589793d) * 180.0d), ((tjcVar.f / 2.0f) + tjcVar.c) * this.W, ((tjcVar.g / 2.0f) + tjcVar.d) * this.H);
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
                tjc tjcVar = this.mediaEntities.get(i2);
                drawEntity(canvas, tjcVar, tjcVar.l, j);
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
