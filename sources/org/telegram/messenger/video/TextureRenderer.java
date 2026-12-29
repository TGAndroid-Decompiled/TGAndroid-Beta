package org.telegram.messenger.video;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import android.view.View;
import java.io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RLottieNative;
public class TextureRenderer {
    private static final String FRAGMENT_EXTERNAL_MASK_SHADER = "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nvarying vec2 MTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform sampler2D sMask;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord) * texture2D(sMask, MTextureCoord).a;\n}\n";
    private static final String FRAGMENT_EXTERNAL_SHADER = "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);}\n";
    private static final String FRAGMENT_MASK_SHADER = "precision highp float;\nvarying vec2 vTextureCoord;\nvarying vec2 MTextureCoord;\nuniform sampler2D sTexture;\nuniform sampler2D sMask;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord) * texture2D(sMask, MTextureCoord).a;\n}\n";
    private static final String FRAGMENT_SHADER = "precision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    private static final String GRADIENT_FRAGMENT_SHADER = "precision highp float;\nvarying vec2 vTextureCoord;\nuniform vec4 gradientTopColor;\nuniform vec4 gradientBottomColor;\nfloat interleavedGradientNoise(vec2 n) {\n    return fract(52.9829189 * fract(.06711056 * n.x + .00583715 * n.y));\n}\nvoid main() {\n  gl_FragColor = mix(gradientTopColor, gradientBottomColor, vTextureCoord.y + (.2 * interleavedGradientNoise(gl_FragCoord.xy) - .1));\n}\n";
    public static final boolean USE_MEDIACODEC = true;
    private static final String VERTEX_SHADER = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    private static final String VERTEX_SHADER_300 = "#version 320 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    private static final String VERTEX_SHADER_MASK = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nattribute vec4 mTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec2 MTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n  MTextureCoord = (uSTMatrix * mTextureCoord).xy;\n}\n";
    private static final String VERTEX_SHADER_MASK_300 = "#version 320 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nin vec4 mTextureCoord;\nout vec2 vTextureCoord;\nout vec2 MTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n  MTextureCoord = (uSTMatrix * mTextureCoord).xy;\n}\n";
    private int NUM_EXTERNAL_SHADER;
    private int NUM_FILTER_SHADER;
    private int NUM_GRADIENT_SHADER;
    private Drawable backgroundDrawable;
    private String backgroundPath;
    private FloatBuffer bitmapVerticesBuffer;
    private boolean blendEnabled;
    private yn0 blur;
    private int blurBlurImageHandle;
    private int blurInputTexCoordHandle;
    private int blurMaskImageHandle;
    private String blurPath;
    private int blurPositionHandle;
    private int blurShaderProgram;
    private int[] blurTexture;
    private FloatBuffer blurVerticesBuffer;
    private ArrayList<xdf> collageParts;
    private int[] collageTextures;
    private final tv6 cropState;
    private FloatBuffer croppedTextureBuffer;
    private ArrayList<cn> emojiDrawables;
    private qk4 filterShaders;
    private int gradientBottomColor;
    private int gradientBottomColorHandle;
    private FloatBuffer gradientTextureBuffer;
    private int gradientTopColor;
    private int gradientTopColorHandle;
    private FloatBuffer gradientVerticesBuffer;
    private int imageHeight;
    private String imagePath;
    private int imageWidth;
    private boolean isPhoto;
    private int[] mProgram;
    private int mTextureID;
    private int[] maPositionHandle;
    private int[] maTextureHandle;
    private FloatBuffer maskTextureBuffer;
    private int[] maskTextureHandle;
    private ArrayList<wdf> mediaEntities;
    private String messagePath;
    private String messageVideoMaskPath;
    private int[] mmTextureHandle;
    private int[] muMVPMatrixHandle;
    private int[] muSTMatrixHandle;
    private int originalHeight;
    private int originalWidth;
    private String paintPath;
    private int[] paintTexture;
    Path path;
    private FloatBuffer renderTextureBuffer;
    private Bitmap roundBitmap;
    private Canvas roundCanvas;
    private Path roundClipPath;
    private int simpleInputTexCoordHandle;
    private int simpleInputTexCoordHandleOES;
    private int simplePositionHandle;
    private int simplePositionHandleOES;
    private int simpleShaderProgram;
    private int simpleShaderProgramOES;
    private int simpleSourceImageHandle;
    private int simpleSourceImageHandleOES;
    private Bitmap stickerBitmap;
    private Canvas stickerCanvas;
    private int[] stickerTexture;
    private int texSizeHandle;
    Paint textColorPaint;
    private FloatBuffer textureBuffer;
    private int transformedHeight;
    private int transformedWidth;
    private boolean useMatrixForImagePath;
    private FloatBuffer verticesBuffer;
    private float videoFps;
    private int videoMaskTexture;
    Paint xRefPaint;
    float[] bitmapData = {-1.0f, 1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f};
    private float[] mMVPMatrix = new float[16];
    private float[] mSTMatrix = new float[16];
    private float[] mSTMatrixIdentity = new float[16];
    private int imagePathIndex = -1;
    private int paintPathIndex = -1;
    private int messagePathIndex = -1;
    private int backgroundPathIndex = -1;
    private final Rect roundSrc = new Rect();
    private final RectF roundDst = new RectF();
    private boolean firstFrame = true;

    public TextureRenderer(defpackage.dw6 r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.util.ArrayList<defpackage.wdf> r34, defpackage.tv6 r35, int r36, int r37, int r38, int r39, int r40, float r41, boolean r42, java.lang.Integer r43, java.lang.Integer r44, defpackage.eib r45, org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r46) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.TextureRenderer.<init>(dw6, java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, tv6, int, int, int, int, int, float, boolean, java.lang.Integer, java.lang.Integer, eib, org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams):void");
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
                    this.path.setFillType(Path.FillType.INVERSE_WINDING);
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

    private int createProgram(String str, String str2, boolean z) {
        int h;
        int glCreateProgram;
        int h2;
        int glCreateProgram2;
        if (z) {
            int h3 = qk4.h(35633, str);
            if (h3 == 0 || (h2 = qk4.h(35632, str2)) == 0 || (glCreateProgram2 = GLES20.glCreateProgram()) == 0) {
                return 0;
            }
            GLES20.glAttachShader(glCreateProgram2, h3);
            GLES20.glAttachShader(glCreateProgram2, h2);
            GLES20.glLinkProgram(glCreateProgram2);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram2, 35714, iArr, 0);
            if (iArr[0] != 1) {
                GLES20.glDeleteProgram(glCreateProgram2);
                return 0;
            }
            return glCreateProgram2;
        }
        int h4 = qk4.h(35633, str);
        if (h4 == 0 || (h = qk4.h(35632, str2)) == 0 || (glCreateProgram = GLES20.glCreateProgram()) == 0) {
            return 0;
        }
        GLES20.glAttachShader(glCreateProgram, h4);
        GLES20.glAttachShader(glCreateProgram, h);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr2, 0);
        if (iArr2[0] != 1) {
            GLES20.glDeleteProgram(glCreateProgram);
            return 0;
        }
        return glCreateProgram;
    }

    private void destroyCollagePart(int i, xdf xdfVar) {
        if (xdfVar != null) {
            rn rnVar = xdfVar.u;
            if (rnVar != null) {
                rnVar.u();
                xdfVar.u = null;
            }
            MediaCodecPlayer mediaCodecPlayer = xdfVar.B;
            if (mediaCodecPlayer != null) {
                mediaCodecPlayer.release();
                xdfVar.B = null;
            }
            SurfaceTexture surfaceTexture = xdfVar.z;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                xdfVar.z = null;
            }
        }
    }

    private void drawBackground() {
        int i = this.NUM_GRADIENT_SHADER;
        if (i >= 0) {
            GLES20.glUseProgram(this.mProgram[i]);
            GLES20.glVertexAttribPointer(this.maPositionHandle[this.NUM_GRADIENT_SHADER], 2, 5126, false, 8, (Buffer) this.gradientVerticesBuffer);
            GLES20.glEnableVertexAttribArray(this.maPositionHandle[this.NUM_GRADIENT_SHADER]);
            GLES20.glVertexAttribPointer(this.maTextureHandle[this.NUM_GRADIENT_SHADER], 2, 5126, false, 8, (Buffer) this.gradientTextureBuffer);
            GLES20.glEnableVertexAttribArray(this.maTextureHandle[this.NUM_GRADIENT_SHADER]);
            GLES20.glUniformMatrix4fv(this.muSTMatrixHandle[this.NUM_GRADIENT_SHADER], 1, false, this.mSTMatrix, 0);
            GLES20.glUniformMatrix4fv(this.muMVPMatrixHandle[this.NUM_GRADIENT_SHADER], 1, false, this.mMVPMatrix, 0);
            GLES20.glUniform4f(this.gradientTopColorHandle, Color.red(this.gradientTopColor) / 255.0f, Color.green(this.gradientTopColor) / 255.0f, Color.blue(this.gradientTopColor) / 255.0f, Color.alpha(this.gradientTopColor) / 255.0f);
            GLES20.glUniform4f(this.gradientBottomColorHandle, Color.red(this.gradientBottomColor) / 255.0f, Color.green(this.gradientBottomColor) / 255.0f, Color.blue(this.gradientBottomColor) / 255.0f, Color.alpha(this.gradientBottomColor) / 255.0f);
            GLES20.glDrawArrays(5, 0, 4);
        } else if (this.backgroundPathIndex >= 0) {
            GLES20.glUseProgram(this.simpleShaderProgram);
            GLES20.glActiveTexture(33984);
            GLES20.glUniform1i(this.simpleSourceImageHandle, 0);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) this.textureBuffer);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
            drawTexture(true, this.paintTexture[this.backgroundPathIndex], -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false, false, -1);
        }
    }

    private void drawCollagePart(int i, xdf xdfVar, long j) {
        if (xdfVar.B != null && xdfVar.b) {
            GLES20.glUseProgram(this.simpleShaderProgramOES);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(36197, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandleOES, 3);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandleOES);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandleOES, 2, 5126, false, 8, (Buffer) xdfVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandleOES);
            GLES20.glVertexAttribPointer(this.simplePositionHandleOES, 2, 5126, false, 8, (Buffer) xdfVar.s);
        } else {
            GLES20.glUseProgram(this.simpleShaderProgram);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandle, 2);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) xdfVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
            GLES20.glVertexAttribPointer(this.simplePositionHandle, 2, 5126, false, 8, (Buffer) xdfVar.s);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void drawEntity(wdf wdfVar, int i, long j) {
        wdf wdfVar2;
        boolean z;
        float f;
        Bitmap bitmap;
        Bitmap bitmap2;
        int i2;
        boolean z2;
        long j2;
        long j3;
        long k;
        int i3;
        boolean z3;
        if (wdfVar.a == 11) {
            long j4 = j / 1000000;
            if (j4 >= wdfVar.V && j4 < wdfVar.W) {
                if (wdfVar.G == null) {
                    try {
                        initTextEntity(wdfVar);
                    } catch (Throwable th) {
                        ug4.g(th, true);
                        return;
                    }
                }
                if (wdfVar.X != null) {
                    View view = wdfVar.I;
                    if ((view instanceof by3) && wdfVar.J != null && wdfVar.G != null) {
                        by3 by3Var = (by3) view;
                        if (by3Var.B(j4)) {
                            wdfVar.G.eraseColor(0);
                            by3Var.draw(wdfVar.J);
                        }
                    }
                }
            } else {
                Bitmap bitmap3 = wdfVar.G;
                if (bitmap3 != null && j4 >= wdfVar.W) {
                    bitmap3.recycle();
                    wdfVar.G = null;
                    return;
                }
                return;
            }
        }
        RLottieNative rLottieNative = wdfVar.D;
        if (rLottieNative != null) {
            Bitmap bitmap4 = wdfVar.G;
            if (bitmap4 != null && wdfVar.Y > 0 && wdfVar.Z > 0) {
                rLottieNative.c((int) wdfVar.E, bitmap4, true);
                Bitmap bitmap5 = wdfVar.G;
                if ((wdfVar.b & 8) != 0) {
                    i3 = i;
                } else {
                    i3 = 0;
                }
                applyRoundRadius(wdfVar, bitmap5, i3);
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, wdfVar.G, 0);
                float f2 = wdfVar.E + wdfVar.F;
                wdfVar.E = f2;
                if (f2 >= wdfVar.D.a[0]) {
                    wdfVar.E = 0.0f;
                }
                int i4 = this.stickerTexture[0];
                float f3 = wdfVar.c;
                float f4 = wdfVar.d;
                float f5 = wdfVar.f;
                float f6 = wdfVar.g;
                float f7 = wdfVar.e;
                if ((wdfVar.b & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                drawTexture(false, i4, f3, f4, f5, f6, f7, z3);
            }
        } else if (wdfVar.K != null) {
            float f8 = wdfVar.E;
            int i5 = (int) f8;
            float f9 = 1.0f;
            if (wdfVar.a == 5) {
                if (this.isPhoto) {
                    j3 = wdfVar.U;
                    j2 = 0;
                } else {
                    j2 = wdfVar.R;
                    j3 = (wdfVar.T - wdfVar.S) + j2;
                }
                long j5 = j / 1000000;
                if (j5 < j2) {
                    f9 = i63.h.getInterpolation(Utilities.i(1.0f - (((float) (j2 - j5)) / 400.0f), 1.0f, 0.0f));
                } else if (j5 > j3) {
                    f9 = i63.h.getInterpolation(Utilities.i(1.0f - (((float) (j5 - j3)) / 400.0f), 1.0f, 0.0f));
                }
                if (f9 > 0.0f) {
                    if (this.isPhoto) {
                        k = Utilities.k(j5, wdfVar.U, 0L);
                    } else {
                        k = Utilities.k((j5 - wdfVar.R) + wdfVar.S, wdfVar.U, 0L);
                    }
                    while (!wdfVar.L) {
                        int[] iArr = wdfVar.K.d;
                        f = 2.0f;
                        if (iArr[3] >= Math.min(k, iArr[4])) {
                            break;
                        }
                        rn rnVar = wdfVar.K;
                        int i6 = rnVar.d[3];
                        rnVar.r(false);
                        int i7 = wdfVar.K.d[3];
                        if (i7 <= i6 && (i7 != 0 || i6 != 0)) {
                            wdfVar.L = true;
                            break;
                        }
                    }
                }
                f = 2.0f;
            } else {
                f = 2.0f;
                float f10 = f8 + wdfVar.F;
                wdfVar.E = f10;
                for (int i8 = (int) f10; i5 != i8; i8--) {
                    wdfVar.K.r(true);
                }
            }
            on onVar = wdfVar.K.w;
            if (onVar != null) {
                bitmap = onVar.b;
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                if (wdfVar.a == 5) {
                    if (this.roundBitmap == null) {
                        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
                        this.roundBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                        this.roundCanvas = new Canvas(this.roundBitmap);
                    }
                    Bitmap bitmap6 = this.roundBitmap;
                    if (bitmap6 != null) {
                        bitmap6.eraseColor(0);
                        this.roundCanvas.save();
                        Path path = this.roundClipPath;
                        if (path == null) {
                            path = new Path();
                            this.roundClipPath = path;
                        }
                        path.rewind();
                        this.roundClipPath.addCircle(this.roundBitmap.getWidth() / f, this.roundBitmap.getHeight() / f, (this.roundBitmap.getWidth() / f) * f9, Path.Direction.CW);
                        this.roundCanvas.clipPath(this.roundClipPath);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        Rect rect = this.roundSrc;
                        if (width >= height) {
                            rect.set((bitmap.getWidth() - bitmap.getHeight()) / 2, 0, bitmap.getWidth() - ((bitmap.getWidth() - bitmap.getHeight()) / 2), bitmap.getHeight());
                        } else {
                            rect.set(0, (bitmap.getHeight() - bitmap.getWidth()) / 2, bitmap.getWidth(), bitmap.getHeight() - ((bitmap.getHeight() - bitmap.getWidth()) / 2));
                        }
                        this.roundDst.set(0.0f, 0.0f, this.roundBitmap.getWidth(), this.roundBitmap.getHeight());
                        this.roundCanvas.drawBitmap(bitmap, this.roundSrc, this.roundDst, (Paint) null);
                        this.roundCanvas.restore();
                    }
                    bitmap2 = this.roundBitmap;
                } else {
                    if (this.stickerCanvas == null && this.stickerBitmap != null) {
                        this.stickerCanvas = new Canvas(this.stickerBitmap);
                        if (this.stickerBitmap.getHeight() != bitmap.getHeight() || this.stickerBitmap.getWidth() != bitmap.getWidth()) {
                            this.stickerCanvas.scale(this.stickerBitmap.getWidth() / bitmap.getWidth(), this.stickerBitmap.getHeight() / bitmap.getHeight());
                        }
                    }
                    Bitmap bitmap7 = this.stickerBitmap;
                    if (bitmap7 != null) {
                        bitmap7.eraseColor(0);
                        this.stickerCanvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                        Bitmap bitmap8 = this.stickerBitmap;
                        if ((wdfVar.b & 8) != 0) {
                            i2 = i;
                        } else {
                            i2 = 0;
                        }
                        applyRoundRadius(wdfVar, bitmap8, i2);
                    }
                    bitmap2 = this.stickerBitmap;
                }
                if (bitmap2 != null) {
                    GLES20.glBindTexture(3553, this.stickerTexture[0]);
                    GLUtils.texImage2D(3553, 0, bitmap2, 0);
                    int i9 = this.stickerTexture[0];
                    float f11 = wdfVar.c;
                    float f12 = wdfVar.d;
                    float f13 = wdfVar.f;
                    float f14 = wdfVar.g;
                    float f15 = wdfVar.e;
                    if ((wdfVar.b & 2) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    drawTexture(false, i9, f11, f12, f13, f14, f15, z2);
                }
            }
        } else {
            if (wdfVar.G != null) {
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, wdfVar.G, 0);
                int i10 = this.stickerTexture[0];
                float f16 = wdfVar.c;
                float f17 = wdfVar.h;
                float f18 = f16 - (f17 / 2.0f);
                float f19 = wdfVar.d;
                float f20 = wdfVar.i;
                float f21 = f19 - (f20 / 2.0f);
                float f22 = wdfVar.f + f17;
                float f23 = f20 + wdfVar.g;
                float f24 = wdfVar.e;
                if (wdfVar.a == 2 && (wdfVar.b & 2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                drawTexture(false, i10, f18, f21, f22, f23, f24, z);
            }
            ArrayList arrayList = wdfVar.k;
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i11 = 0; i11 < wdfVar.k.size(); i11++) {
                    vdf vdfVar = (vdf) wdfVar.k.get(i11);
                    if (vdfVar != null && (wdfVar2 = vdfVar.b) != null) {
                        drawEntity(wdfVar2, wdfVar.l, j);
                    }
                }
            }
        }
    }

    private void drawTexture(boolean z, int i, float f, float f2, float f3, float f4, float f5, boolean z2, boolean z3, int i2) {
        FloatBuffer floatBuffer;
        FloatBuffer floatBuffer2;
        if (!this.blendEnabled) {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            this.blendEnabled = true;
        }
        int i3 = (f > (-10000.0f) ? 1 : (f == (-10000.0f) ? 0 : -1));
        float[] fArr = this.bitmapData;
        if (i3 <= 0) {
            fArr[0] = -1.0f;
            fArr[1] = 1.0f;
            fArr[2] = 1.0f;
            fArr[3] = 1.0f;
            fArr[4] = -1.0f;
            fArr[5] = -1.0f;
            fArr[6] = 1.0f;
            fArr[7] = -1.0f;
        } else {
            float f6 = (f * 2.0f) - 1.0f;
            float f7 = ((1.0f - f2) * 2.0f) - 1.0f;
            fArr[0] = f6;
            fArr[1] = f7;
            float f8 = (f3 * 2.0f) + f6;
            fArr[2] = f8;
            fArr[3] = f7;
            fArr[4] = f6;
            float f9 = f7 - (f4 * 2.0f);
            fArr[5] = f9;
            fArr[6] = f8;
            fArr[7] = f9;
        }
        float f10 = fArr[0];
        float f11 = fArr[2];
        float f12 = (f10 + f11) / 2.0f;
        if (z2) {
            fArr[2] = f10;
            fArr[0] = f11;
            float f13 = fArr[6];
            fArr[6] = fArr[4];
            fArr[4] = f13;
        }
        if (f5 != 0.0f) {
            float f14 = this.transformedWidth / this.transformedHeight;
            float f15 = (fArr[5] + fArr[1]) / 2.0f;
            int i4 = 0;
            for (int i5 = 4; i4 < i5; i5 = 4) {
                float[] fArr2 = this.bitmapData;
                int i6 = i4 << 1;
                int i7 = i6 + 1;
                double d = fArr2[i6] - f12;
                double d2 = f5;
                double d3 = (fArr2[i7] - f15) / f14;
                fArr2[i6] = ((float) ((Math.cos(d2) * d) - (Math.sin(d2) * d3))) + f12;
                this.bitmapData[i7] = (((float) nu8.d(d2, d3, d * Math.sin(d2))) * f14) + f15;
                i4++;
            }
        }
        this.bitmapVerticesBuffer.put(this.bitmapData).position(0);
        int i8 = this.simplePositionHandle;
        if (z3) {
            floatBuffer = this.verticesBuffer;
        } else {
            floatBuffer = this.bitmapVerticesBuffer;
        }
        GLES20.glVertexAttribPointer(i8, 2, 5126, false, 8, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
        int i9 = this.simpleInputTexCoordHandle;
        if (z3) {
            floatBuffer2 = this.croppedTextureBuffer;
        } else {
            floatBuffer2 = this.textureBuffer;
        }
        GLES20.glVertexAttribPointer(i9, 2, 5126, false, 8, (Buffer) floatBuffer2);
        if (z) {
            GLES20.glBindTexture(3553, i);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    private FloatBuffer floats(float[] fArr) {
        FloatBuffer m = h50.m(ByteBuffer.allocateDirect(fArr.length << 2));
        m.put(fArr).position(0);
        return m;
    }

    private void initCollagePart(int i, xdf xdfVar) {
        float f;
        vm2 vm2Var;
        MediaCodecPlayer mediaCodecPlayer;
        AtomicInteger atomicInteger = new AtomicInteger(xdfVar.l);
        AtomicInteger atomicInteger2 = new AtomicInteger(xdfVar.m);
        AtomicInteger atomicInteger3 = new AtomicInteger(0);
        boolean z = xdfVar.b;
        int[] iArr = this.collageTextures;
        if (z) {
            GLES20.glBindTexture(36197, iArr[i]);
            GLES20.glTexParameteri(36197, 10241, 9728);
            GLES20.glTexParameteri(36197, 10240, 9728);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.collageTextures[i]);
            xdfVar.z = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(xdfVar.l, xdfVar.m);
            try {
                mediaCodecPlayer = new MediaCodecPlayer(xdfVar.d, new Surface(xdfVar.z));
                xdfVar.B = mediaCodecPlayer;
            } catch (Exception e) {
                ug4.g(e, true);
                xdfVar.B = null;
                mediaCodecPlayer = null;
            }
            if (mediaCodecPlayer != null) {
                atomicInteger.set(mediaCodecPlayer.getOrientedWidth());
                atomicInteger2.set(xdfVar.B.getOrientedHeight());
                atomicInteger3.set(xdfVar.B.getOrientation());
            } else {
                xdfVar.z.release();
                xdfVar.z = null;
                GLES20.glDeleteTextures(1, this.collageTextures, i);
                GLES20.glGenTextures(1, this.collageTextures, i);
                GLES20.glBindTexture(3553, this.collageTextures[i]);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                rn rnVar = new rn(new File(xdfVar.d), true, 0L, 0, null, null, null, 0L, t9f.w0, true, 512, 512, null, 0, true);
                xdfVar.u = rnVar;
                if (rnVar.y && rnVar.i0) {
                    gn4.h("Failed to decode with ffmpeg software codecs");
                    return;
                }
                xdfVar.v = 1000.0f / rnVar.d[5];
                Bitmap r = rnVar.r(false);
                if (r != null) {
                    GLUtils.texImage2D(3553, 0, r, 0);
                }
                atomicInteger.set(xdfVar.u.getIntrinsicWidth());
                atomicInteger2.set(xdfVar.u.getIntrinsicHeight());
                atomicInteger3.set(xdfVar.u.d[2]);
            }
        } else {
            GLES20.glBindTexture(3553, iArr[i]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inMutable = true;
            Bitmap decodeFile = BitmapFactory.decodeFile(xdfVar.d, options);
            Pair P0 = nm.P0(xdfVar.d);
            if (((Integer) P0.first).intValue() != 0 || ((Integer) P0.second).intValue() != 0) {
                Matrix matrix = new Matrix();
                if (((Integer) P0.second).intValue() != 0) {
                    float f2 = -1.0f;
                    if (((Integer) P0.second).intValue() == 1) {
                        f = -1.0f;
                    } else {
                        f = 1.0f;
                    }
                    if (((Integer) P0.second).intValue() != 2) {
                        f2 = 1.0f;
                    }
                    matrix.postScale(f, f2);
                }
                if (((Integer) P0.first).intValue() != 0) {
                    matrix.postRotate(((Integer) P0.first).intValue());
                }
                decodeFile = Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true);
            }
            Bitmap bitmap = decodeFile;
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            atomicInteger.set(bitmap.getWidth());
            atomicInteger2.set(bitmap.getHeight());
        }
        float a = xdfVar.r.a(2.0f) - 1.0f;
        um2 um2Var = xdfVar.r;
        um2 um2Var2 = xdfVar.r;
        um2 um2Var3 = xdfVar.r;
        um2 um2Var4 = xdfVar.r;
        int i2 = um2Var4.a.c;
        int i3 = um2Var4.c;
        float[] fArr = {a, -(((2.0f / um2Var.a.c) * um2Var.c) - 1.0f), um2Var.b(2.0f) - 1.0f, -(((2.0f / um2Var2.a.c) * um2Var2.c) - 1.0f), um2Var2.a(2.0f) - 1.0f, -(((2.0f / um2Var3.a.c) * (um2Var3.c + 1)) - 1.0f), um2Var3.b(2.0f) - 1.0f, -(((2.0f / i2) * (i3 + 1)) - 1.0f)};
        float f3 = this.transformedWidth / vm2Var.d[i3];
        float f4 = this.transformedHeight / i2;
        int i4 = atomicInteger.get();
        int i5 = atomicInteger2.get();
        int i6 = atomicInteger3.get();
        float f5 = i4;
        float f6 = i5;
        float max = 1.0f / Math.max(f3 / f5, f4 / f6);
        float f7 = ((f3 * max) / f5) / 2.0f;
        float f8 = ((f4 * max) / f6) / 2.0f;
        if ((i6 / 90) % 2 == 1) {
            f8 = f7;
            f7 = f8;
        }
        float f9 = 0.5f - f7;
        float f10 = 0.5f - f8;
        float f11 = f7 + 0.5f;
        float f12 = f8 + 0.5f;
        float[] fArr2 = {f9, f10, f11, f10, f9, f12, f11, f12};
        while (i6 > 0) {
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            fArr2[0] = fArr2[4];
            fArr2[1] = fArr2[5];
            fArr2[4] = fArr2[6];
            fArr2[5] = fArr2[7];
            fArr2[6] = fArr2[2];
            fArr2[7] = fArr2[3];
            fArr2[2] = f13;
            fArr2[3] = f14;
            i6 -= 90;
        }
        while (i6 < 0) {
            float f15 = fArr2[0];
            float f16 = fArr2[1];
            fArr2[0] = fArr2[2];
            fArr2[1] = fArr2[3];
            fArr2[2] = fArr2[6];
            fArr2[3] = fArr2[7];
            fArr2[6] = fArr2[4];
            fArr2[7] = fArr2[5];
            fArr2[4] = f15;
            fArr2[5] = f16;
            i6 += 90;
        }
        xdfVar.s = floats(fArr);
        xdfVar.t = floats(fArr2);
    }

    private void initLinkEntity(wdf wdfVar) {
        gd6 gd6Var = new gd6(org.telegram.messenger.a.b, wdfVar.Q);
        gd6Var.b0 = true;
        gd6Var.b(t9f.w0, wdfVar.a0, false);
        boolean e = gd6Var.e();
        byte b = wdfVar.b;
        if (e) {
            gd6Var.setPreviewType(b);
        } else {
            gd6Var.c(b, wdfVar.l);
        }
        int i = wdfVar.q;
        int i2 = gd6Var.f;
        gd6Var.setMaxWidth(i + i2 + i2);
        gd6Var.measure(View.MeasureSpec.makeMeasureSpec(wdfVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(wdfVar.r, 1073741824));
        gd6Var.layout(0, 0, wdfVar.q, wdfVar.r);
        float f = wdfVar.f * this.transformedWidth;
        int i3 = wdfVar.q;
        float f2 = f / i3;
        wdfVar.G = Bitmap.createBitmap(((int) (i3 * f2)) + 16, ((int) (wdfVar.r * f2)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(wdfVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f2, f2);
        gd6Var.draw(canvas);
        float f3 = 16.0f * f2;
        wdfVar.h = f3 / this.transformedWidth;
        wdfVar.i = f3 / this.transformedHeight;
    }

    private void initLocationEntity(wdf wdfVar) {
        float f;
        float f2;
        byte b = wdfVar.a;
        cl6 cl6Var = new cl6(org.telegram.messenger.a.b, wdfVar.Q);
        cl6Var.setIsVideo(true);
        cl6Var.setText(wdfVar.j);
        cl6Var.e(wdfVar.b, wdfVar.l);
        if (wdfVar.P != null && wdfVar.k.isEmpty()) {
            cl6Var.d(t9f.w0, wdfVar.P.c);
        }
        cl6Var.setMaxWidth(wdfVar.q);
        if (wdfVar.k.size() == 1) {
            cl6Var.y = true;
            cl6Var.c = true;
            cl6Var.requestLayout();
        }
        cl6Var.measure(View.MeasureSpec.makeMeasureSpec(wdfVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(wdfVar.r, 1073741824));
        cl6Var.layout(0, 0, wdfVar.q, wdfVar.r);
        float f3 = wdfVar.f * this.transformedWidth;
        float f4 = wdfVar.q;
        float f5 = f3 / f4;
        wdfVar.G = Bitmap.createBitmap(((int) (f4 * f5)) + 16, ((int) (wdfVar.r * f5)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(wdfVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f5, f5);
        cl6Var.draw(canvas);
        float f6 = 16.0f * f5;
        wdfVar.h = f6 / this.transformedWidth;
        wdfVar.i = f6 / this.transformedHeight;
        if (wdfVar.k.size() == 1) {
            vdf vdfVar = (vdf) wdfVar.k.get(0);
            wdf wdfVar2 = new wdf();
            vdfVar.b = wdfVar2;
            wdfVar2.j = vdfVar.a;
            wdfVar2.b = vdfVar.c;
            RectF rectF = new RectF();
            float f7 = cl6Var.M;
            float f8 = cl6Var.d.left + 2.25f;
            float f9 = cl6Var.H;
            float f10 = cl6Var.N;
            float f11 = cl6Var.R;
            float f12 = f9 * 21.33f;
            rectF.set((f8 * f9) + f7, oq1.x(f11, f12, 2.0f, f10), mob.g(f8, 21.33f, f9, f7), sh4.x(f12, f11, 2.0f, f10));
            float centerX = ((rectF.centerX() / wdfVar.q) * wdfVar.f) + wdfVar.c;
            float f13 = wdfVar.d;
            float centerY = rectF.centerY() / wdfVar.r;
            float f14 = wdfVar.g;
            float f15 = (centerY * f14) + f13;
            if (wdfVar.e != 0.0f) {
                float f16 = (wdfVar.f / 2.0f) + wdfVar.c;
                float f17 = (f14 / 2.0f) + wdfVar.d;
                float f18 = this.transformedWidth / this.transformedHeight;
                double d = centerX - f16;
                double d2 = (f15 - f17) / f18;
                f2 = 2.0f;
                float cos = ((float) ((Math.cos(-f) * d) - (Math.sin(-wdfVar.e) * d2))) + f16;
                f15 = (((float) nu8.d(-wdfVar.e, d2, Math.sin(-wdfVar.e) * d)) * f18) + f17;
                centerX = cos;
            } else {
                f2 = 2.0f;
            }
            vdfVar.b.f = (rectF.width() / wdfVar.q) * wdfVar.f;
            vdfVar.b.g = (rectF.height() / wdfVar.r) * wdfVar.g;
            wdf wdfVar3 = vdfVar.b;
            float f19 = wdfVar3.f * 1.2f;
            wdfVar3.f = f19;
            float f20 = wdfVar3.g * 1.2f;
            wdfVar3.g = f20;
            wdfVar3.c = centerX - (f19 / f2);
            wdfVar3.d = f15 - (f20 / f2);
            wdfVar3.e = wdfVar.e;
            initStickerEntity(wdfVar3);
        }
    }

    public void initStickerEntity(wdf wdfVar) {
        tv6 tv6Var;
        tv6 tv6Var2;
        int i = (int) (wdfVar.f * this.transformedWidth);
        wdfVar.Y = i;
        int i2 = (int) (wdfVar.g * this.transformedHeight);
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
        float f = 0.0f;
        if ((b & 1) != 0) {
            if (i > 0 && i3 > 0) {
                wdfVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(wdfVar.j, null, null, null, 0, null);
                wdfVar.D = a;
                if (a != null) {
                    f = a.a[1] / this.videoFps;
                }
                wdfVar.F = f;
            }
        } else if ((b & 4) != 0) {
            wdfVar.L = false;
            rn rnVar = new rn(new File(wdfVar.j), true, 0L, 0, null, null, null, 0L, t9f.w0, true, 512, 512, null, 0, true);
            wdfVar.K = rnVar;
            wdfVar.F = rnVar.d[5] / this.videoFps;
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
            if (decodeFile != null && (tv6Var = wdfVar.u) != null) {
                decodeFile = Bitmap.createBitmap((int) Math.max(1.0f, tv6Var.e * decodeFile.getWidth()), (int) Math.max(1.0f, wdfVar.u.f * wdfVar.G.getHeight()), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(decodeFile);
                canvas.translate(decodeFile.getWidth() / 2.0f, decodeFile.getHeight() / 2.0f);
                canvas.rotate(-wdfVar.u.z);
                int width = wdfVar.G.getWidth();
                int height = wdfVar.G.getHeight();
                tv6 tv6Var3 = wdfVar.u;
                if (((tv6Var3.z + tv6Var3.k) / 90) % 2 == 1) {
                    width = wdfVar.G.getHeight();
                    height = wdfVar.G.getWidth();
                }
                tv6 tv6Var4 = wdfVar.u;
                float f2 = tv6Var4.e;
                float f3 = tv6Var4.f;
                float f4 = width;
                float f5 = height;
                canvas.clipRect(((-width) * f2) / 2.0f, ((-height) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                float f6 = wdfVar.u.c;
                canvas.scale(f6, f6);
                tv6 tv6Var5 = wdfVar.u;
                canvas.translate(tv6Var5.a * f4, tv6Var5.b * f5);
                canvas.rotate(wdfVar.u.d + tv6Var2.k);
                if (wdfVar.u.l) {
                    canvas.scale(-1.0f, 1.0f);
                }
                canvas.rotate(wdfVar.u.z);
                canvas.translate((-wdfVar.G.getWidth()) / 2.0f, (-wdfVar.G.getHeight()) / 2.0f);
                canvas.drawBitmap(wdfVar.G, 0.0f, 0.0f, (Paint) null);
                wdfVar.G.recycle();
                wdfVar.G = decodeFile;
            }
            if (wdfVar.a == 2 && decodeFile != null) {
                wdfVar.s = nm.M(12.0f) / Math.min(wdfVar.q, wdfVar.r);
                Pair P0 = nm.P0(wdfVar.j);
                wdfVar.e = (float) (wdfVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                    float f7 = wdfVar.c;
                    float f8 = wdfVar.f;
                    float f9 = (f8 / 2.0f) + f7;
                    float f10 = wdfVar.d;
                    float f11 = wdfVar.g;
                    float f12 = (f11 / 2.0f) + f10;
                    float f13 = this.transformedWidth;
                    float f14 = this.transformedHeight;
                    float f15 = (f8 * f13) / f14;
                    float f16 = (f11 * f14) / f13;
                    wdfVar.f = f16;
                    wdfVar.g = f15;
                    wdfVar.c = f9 - (f16 / 2.0f);
                    wdfVar.d = f12 - (f15 / 2.0f);
                }
                applyRoundRadius(wdfVar, wdfVar.G, 0);
            } else if (decodeFile != null) {
                float width2 = decodeFile.getWidth() / wdfVar.G.getHeight();
                if (width2 > 1.0f) {
                    float f17 = wdfVar.g;
                    float f18 = f17 / width2;
                    wdfVar.d = oq1.x(f17, f18, 2.0f, wdfVar.d);
                    wdfVar.g = f18;
                } else if (width2 < 1.0f) {
                    float f19 = wdfVar.f;
                    float f20 = width2 * f19;
                    wdfVar.c = oq1.x(f19, f20, 2.0f, wdfVar.c);
                    wdfVar.f = f20;
                }
            }
        }
    }

    private void initTextEntity(final wdf wdfVar) {
        int i;
        int i2;
        int i3;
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
                            float f6 = TextureRenderer.this.transformedWidth / TextureRenderer.this.transformedHeight;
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
                            TextureRenderer.this.initStickerEntity(wdfVar5);
                        }
                    }
                };
                int i6 = vdfVar.offset;
                spannableString.setSpan(nnVar, i6, vdfVar.length + i6, 33);
            }
            i4 = i5;
        }
        by3Var.setText(oz3.m(spannableString, by3Var.getPaint().getFontMetricsInt(), false, null, 0));
        by3Var.setTextColor(wdfVar.l);
        Editable text = by3Var.getText();
        if (text != null) {
            for (lz3 lz3Var : (lz3[]) text.getSpans(0, text.length(), lz3.class)) {
                lz3Var.b = 0.85f;
            }
        }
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
        if (wdfVar.a == 11) {
            by3Var.setMaxLines(3);
            be1.v(by3Var, wdfVar.b);
        }
        by3Var.measure(View.MeasureSpec.makeMeasureSpec(wdfVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(wdfVar.r, 1073741824));
        by3Var.layout(0, 0, wdfVar.q, wdfVar.r);
        wdfVar.G = Bitmap.createBitmap(wdfVar.q, wdfVar.r, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(wdfVar.G);
        if (wdfVar.a == 11 && wdfVar.X != null) {
            by3Var.setTallFrame(true);
            by3Var.setSpokenWords(wdfVar.X);
            by3Var.B(wdfVar.V);
            wdfVar.I = by3Var;
            wdfVar.J = canvas;
        }
        by3Var.draw(canvas);
    }

    private boolean isCollage() {
        if (this.collageParts != null) {
            return true;
        }
        return false;
    }

    private void stepCollagePart(int i, xdf xdfVar, long j) {
        boolean z;
        rn rnVar;
        float f;
        Bitmap r;
        long j2;
        long j3 = (j / 1000000) - xdfVar.f;
        float f2 = xdfVar.k;
        long j4 = xdfVar.o;
        long k = Utilities.k(j3, f2 * ((float) j4), xdfVar.j * ((float) j4));
        MediaCodecPlayer mediaCodecPlayer = xdfVar.B;
        if (mediaCodecPlayer != null) {
            mediaCodecPlayer.ensure(k);
            xdfVar.z.updateTexImage();
            return;
        }
        rn rnVar2 = xdfVar.u;
        if (rnVar2 != null) {
            int i2 = rnVar2.d[3];
            if (i2 <= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((k < i2 || (z && k > 1000)) && rnVar2.h0 != null) {
                rnVar2.h0.g(k, true);
            }
            do {
                rnVar = xdfVar.u;
                int i3 = rnVar.d[3];
                f = (float) k;
                if ((xdfVar.v * 2.0f) + i3 >= f) {
                    break;
                }
                j2 = i3;
                if (rnVar.h0 != null) {
                    rnVar.h0.c(null, false, rnVar.k0, rnVar.l0, false);
                }
                rnVar = xdfVar.u;
            } while (rnVar.d[3] != j2);
            if ((z || f > rnVar.d[3] - (xdfVar.v / 2.0f)) && (r = rnVar.r(false)) != null) {
                GLES20.glBindTexture(3553, this.collageTextures[i]);
                GLUtils.texImage2D(3553, 0, r, 0);
            }
        }
    }

    public void changeFragmentShader(String str, String str2, boolean z) {
        String str3;
        int createProgram;
        int createProgram2;
        if (this.messageVideoMaskPath != null) {
            if (z) {
                str3 = "#version 320 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nin vec4 mTextureCoord;\nout vec2 vTextureCoord;\nout vec2 MTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n  MTextureCoord = (uSTMatrix * mTextureCoord).xy;\n}\n";
            } else {
                str3 = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nattribute vec4 mTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec2 MTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n  MTextureCoord = (uSTMatrix * mTextureCoord).xy;\n}\n";
            }
        } else if (z) {
            str3 = "#version 320 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        } else {
            str3 = "uniform mat4 uMVPMatrix;\nuniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        }
        int i = this.NUM_EXTERNAL_SHADER;
        if (i >= 0 && i < this.mProgram.length && (createProgram2 = createProgram(str3, str, z)) != 0) {
            GLES20.glDeleteProgram(this.mProgram[this.NUM_EXTERNAL_SHADER]);
            this.mProgram[this.NUM_EXTERNAL_SHADER] = createProgram2;
            this.texSizeHandle = GLES20.glGetUniformLocation(createProgram2, "texSize");
        }
        int i2 = this.NUM_FILTER_SHADER;
        if (i2 >= 0 && i2 < this.mProgram.length && (createProgram = createProgram(str3, str2, z)) != 0) {
            GLES20.glDeleteProgram(this.mProgram[this.NUM_FILTER_SHADER]);
            this.mProgram[this.NUM_FILTER_SHADER] = createProgram;
        }
    }

    public void drawFrame(SurfaceTexture surfaceTexture, long j) {
        int i;
        int i2;
        int i3;
        float[] fArr;
        int i4;
        int i5;
        int i6;
        int i7;
        FloatBuffer floatBuffer;
        boolean z;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        if (this.isPhoto) {
            drawBackground();
            i3 = 3042;
            i6 = 0;
            i = 33985;
            i7 = 33984;
        } else {
            surfaceTexture.getTransformMatrix(this.mSTMatrix);
            if (z21.a && this.firstFrame) {
                StringBuilder sb = new StringBuilder();
                int i11 = 0;
                while (true) {
                    float[] fArr2 = this.mSTMatrix;
                    i = 33985;
                    if (i11 >= fArr2.length) {
                        break;
                    }
                    sb.append(fArr2[i11]);
                    sb.append(", ");
                    i11++;
                }
                ug4.b("stMatrix = " + ((Object) sb));
                this.firstFrame = false;
            } else {
                i = 33985;
            }
            if (this.blendEnabled) {
                GLES20.glDisable(3042);
                this.blendEnabled = false;
            }
            qk4 qk4Var = this.filterShaders;
            if (qk4Var != null) {
                qk4Var.P0 = this.mSTMatrix;
                qk4Var.W0 = false;
                GLES20.glViewport(0, 0, this.originalWidth, this.originalHeight);
                this.filterShaders.f();
                this.filterShaders.d();
                this.filterShaders.e();
                this.filterShaders.c();
                boolean b = this.filterShaders.b();
                GLES20.glBindFramebuffer(36160, 0);
                int i12 = this.transformedWidth;
                if (i12 != this.originalWidth || this.transformedHeight != this.originalHeight) {
                    GLES20.glViewport(0, 0, i12, this.transformedHeight);
                }
                int g = this.filterShaders.g(!b);
                int i13 = this.NUM_FILTER_SHADER;
                i3 = 3042;
                fArr = this.mSTMatrixIdentity;
                i4 = i13;
                i5 = g;
                i6 = b;
                i2 = 3553;
            } else {
                int i14 = this.mTextureID;
                int i15 = this.NUM_EXTERNAL_SHADER;
                i2 = 36197;
                i3 = 3042;
                fArr = this.mSTMatrix;
                i4 = i15;
                i5 = i14;
                i6 = 0;
            }
            drawBackground();
            i7 = 33984;
            GLES20.glUseProgram(this.mProgram[i4]);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(i2, i5);
            if (this.messageVideoMaskPath != null && this.videoMaskTexture != -1) {
                GLES20.glActiveTexture(i);
                GLES20.glBindTexture(3553, this.videoMaskTexture);
                GLES20.glUniform1i(this.maskTextureHandle[i4], 1);
            }
            GLES20.glVertexAttribPointer(this.maPositionHandle[i4], 2, 5126, false, 8, (Buffer) this.verticesBuffer);
            GLES20.glEnableVertexAttribArray(this.maPositionHandle[i4]);
            int i16 = this.maTextureHandle[i4];
            if (this.useMatrixForImagePath) {
                floatBuffer = this.croppedTextureBuffer;
            } else {
                floatBuffer = this.renderTextureBuffer;
            }
            GLES20.glVertexAttribPointer(i16, 2, 5126, false, 8, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.maTextureHandle[i4]);
            if (this.messageVideoMaskPath != null && this.videoMaskTexture != -1) {
                GLES20.glVertexAttribPointer(this.mmTextureHandle[i4], 2, 5126, false, 8, (Buffer) this.maskTextureBuffer);
                GLES20.glEnableVertexAttribArray(this.mmTextureHandle[i4]);
            }
            int i17 = this.texSizeHandle;
            if (i17 != 0) {
                GLES20.glUniform2f(i17, this.transformedWidth, this.transformedHeight);
            }
            GLES20.glUniformMatrix4fv(this.muSTMatrixHandle[i4], 1, false, fArr, 0);
            GLES20.glUniformMatrix4fv(this.muMVPMatrixHandle[i4], 1, false, this.mMVPMatrix, 0);
            GLES20.glDrawArrays(5, 0, 4);
        }
        if (this.blur != null) {
            if (!this.blendEnabled) {
                GLES20.glEnable(i3);
                GLES20.glBlendFunc(1, 771);
                this.blendEnabled = true;
            }
            if (this.imagePath != null && (iArr = this.paintTexture) != null) {
                i8 = iArr[0];
                i9 = this.imageWidth;
                i10 = this.imageHeight;
            } else {
                qk4 qk4Var2 = this.filterShaders;
                if (qk4Var2 != null) {
                    i8 = qk4Var2.g(i6 ^ 1);
                    qk4 qk4Var3 = this.filterShaders;
                    int i18 = qk4Var3.X0;
                    i10 = qk4Var3.Y0;
                    i9 = i18;
                } else {
                    i8 = -1;
                    i9 = 1;
                    i10 = 1;
                }
            }
            if (i8 != -1) {
                this.blur.a(i8, i9, i10, null);
                GLES20.glViewport(0, 0, this.transformedWidth, this.transformedHeight);
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glUseProgram(this.blurShaderProgram);
                GLES20.glEnableVertexAttribArray(this.blurInputTexCoordHandle);
                GLES20.glVertexAttribPointer(this.blurInputTexCoordHandle, 2, 5126, false, 8, (Buffer) this.gradientTextureBuffer);
                GLES20.glEnableVertexAttribArray(this.blurPositionHandle);
                GLES20.glVertexAttribPointer(this.blurPositionHandle, 2, 5126, false, 8, (Buffer) this.blurVerticesBuffer);
                GLES20.glUniform1i(this.blurBlurImageHandle, 0);
                GLES20.glActiveTexture(i7);
                GLES20.glBindTexture(3553, this.blur.s[2]);
                GLES20.glUniform1i(this.blurMaskImageHandle, 1);
                GLES20.glActiveTexture(i);
                GLES20.glBindTexture(3553, this.blurTexture[0]);
                GLES20.glDrawArrays(5, 0, 4);
            }
        }
        if (isCollage()) {
            for (int i19 = 0; i19 < this.collageParts.size(); i19++) {
                stepCollagePart(i19, this.collageParts.get(i19), j);
                drawCollagePart(i19, this.collageParts.get(i19), j);
            }
        }
        if (this.isPhoto || this.paintTexture != null || this.stickerTexture != null) {
            GLES20.glUseProgram(this.simpleShaderProgram);
            GLES20.glActiveTexture(i7);
            GLES20.glUniform1i(this.simpleSourceImageHandle, 0);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) this.textureBuffer);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
        }
        if (this.imagePathIndex >= 0 && !isCollage()) {
            int i20 = this.paintTexture[this.imagePathIndex];
            if (this.useMatrixForImagePath && this.isPhoto) {
                z = true;
            } else {
                z = false;
            }
            drawTexture(true, i20, -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false, z, -1);
        }
        int i21 = this.paintPathIndex;
        if (i21 >= 0) {
            drawTexture(true, this.paintTexture[i21], -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false, false, -1);
        }
        int i22 = this.messagePathIndex;
        if (i22 >= 0) {
            drawTexture(true, this.paintTexture[i22], -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false, false, -1);
        }
        if (this.stickerTexture != null) {
            int size = this.mediaEntities.size();
            for (int i23 = 0; i23 < size; i23++) {
                drawEntity(this.mediaEntities.get(i23), this.mediaEntities.get(i23).l, j);
            }
        }
    }

    public int getTextureId() {
        return this.mTextureID;
    }

    public void release() {
        ArrayList<wdf> arrayList = this.mediaEntities;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                wdf wdfVar = this.mediaEntities.get(i);
                RLottieNative rLottieNative = wdfVar.D;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                rn rnVar = wdfVar.K;
                if (rnVar != null) {
                    rnVar.u();
                }
                View view = wdfVar.I;
                if (view instanceof sx3) {
                    sx3 sx3Var = (sx3) view;
                    nn.release(sx3Var, sx3Var.I);
                }
                Bitmap bitmap = wdfVar.G;
                if (bitmap != null) {
                    bitmap.recycle();
                    wdfVar.G = null;
                }
            }
        }
        ArrayList<xdf> arrayList2 = this.collageParts;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                arrayList2.get(i2);
                i2++;
                for (int i3 = 0; i3 < this.collageParts.size(); i3++) {
                    destroyCollagePart(i3, this.collageParts.get(i3));
                }
            }
        }
    }

    public void setBreakStrategy(by3 by3Var) {
        by3Var.setBreakStrategy(0);
    }

    public void surfaceCreated() {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.TextureRenderer.surfaceCreated():void");
    }

    private void drawTexture(boolean z, int i, float f, float f2, float f3, float f4, float f5, boolean z2) {
        drawTexture(z, i, f, f2, f3, f4, f5, z2, false, -1);
    }

    private void drawTexture(boolean z, int i) {
        drawTexture(z, i, -10000.0f, -10000.0f, -10000.0f, -10000.0f, 0.0f, false);
    }
}
