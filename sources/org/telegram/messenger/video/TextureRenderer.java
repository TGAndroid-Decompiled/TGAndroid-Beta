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
import java.nio.ByteOrder;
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
    private hn0 blur;
    private int blurBlurImageHandle;
    private int blurInputTexCoordHandle;
    private int blurMaskImageHandle;
    private String blurPath;
    private int blurPositionHandle;
    private int blurShaderProgram;
    private int[] blurTexture;
    private FloatBuffer blurVerticesBuffer;
    private ArrayList<vmc> collageParts;
    private int[] collageTextures;
    private final nt6 cropState;
    private FloatBuffer croppedTextureBuffer;
    private ArrayList<pm> emojiDrawables;
    private gj4 filterShaders;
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
    private ArrayList<umc> mediaEntities;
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

    public TextureRenderer(defpackage.xt6 r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.util.ArrayList<defpackage.umc> r35, defpackage.nt6 r36, int r37, int r38, int r39, int r40, int r41, float r42, boolean r43, java.lang.Integer r44, java.lang.Integer r45, defpackage.jgb r46, org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r47) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.TextureRenderer.<init>(xt6, java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, nt6, int, int, int, int, int, float, boolean, java.lang.Integer, java.lang.Integer, jgb, org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams):void");
    }

    private void applyRoundRadius(umc umcVar, Bitmap bitmap, int i) {
        if (bitmap != null && umcVar != null) {
            if (umcVar.s != 0.0f || i != 0) {
                if (umcVar.M == null) {
                    umcVar.M = new Canvas(bitmap);
                }
                if (umcVar.s != 0.0f) {
                    if (this.path == null) {
                        this.path = new Path();
                    }
                    if (this.xRefPaint == null) {
                        Paint paint = new Paint(1);
                        this.xRefPaint = paint;
                        paint.setColor(-16777216);
                        this.xRefPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    }
                    float min = Math.min(bitmap.getWidth(), bitmap.getHeight()) * umcVar.s;
                    this.path.rewind();
                    this.path.addRoundRect(new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), min, min, Path.Direction.CCW);
                    this.path.setFillType(Path.FillType.INVERSE_WINDING);
                    umcVar.M.drawPath(this.path, this.xRefPaint);
                }
                if (i != 0) {
                    if (this.textColorPaint == null) {
                        Paint paint2 = new Paint(1);
                        this.textColorPaint = paint2;
                        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    }
                    this.textColorPaint.setColor(i);
                    umcVar.M.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), this.textColorPaint);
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
            int h3 = gj4.h(35633, str);
            if (h3 == 0 || (h2 = gj4.h(35632, str2)) == 0 || (glCreateProgram2 = GLES20.glCreateProgram()) == 0) {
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
        int h4 = gj4.h(35633, str);
        if (h4 == 0 || (h = gj4.h(35632, str2)) == 0 || (glCreateProgram = GLES20.glCreateProgram()) == 0) {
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

    private void destroyCollagePart(int i, vmc vmcVar) {
        if (vmcVar != null) {
            en enVar = vmcVar.u;
            if (enVar != null) {
                enVar.u();
                vmcVar.u = null;
            }
            MediaCodecPlayer mediaCodecPlayer = vmcVar.B;
            if (mediaCodecPlayer != null) {
                mediaCodecPlayer.release();
                vmcVar.B = null;
            }
            SurfaceTexture surfaceTexture = vmcVar.z;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                vmcVar.z = null;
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

    private void drawCollagePart(int i, vmc vmcVar, long j) {
        if (vmcVar.B != null && vmcVar.b) {
            GLES20.glUseProgram(this.simpleShaderProgramOES);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(36197, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandleOES, 3);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandleOES);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandleOES, 2, 5126, false, 8, (Buffer) vmcVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandleOES);
            GLES20.glVertexAttribPointer(this.simplePositionHandleOES, 2, 5126, false, 8, (Buffer) vmcVar.s);
        } else {
            GLES20.glUseProgram(this.simpleShaderProgram);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandle, 2);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) vmcVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
            GLES20.glVertexAttribPointer(this.simplePositionHandle, 2, 5126, false, 8, (Buffer) vmcVar.s);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void drawEntity(umc umcVar, int i, long j) {
        umc umcVar2;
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
        if (umcVar.a == 11) {
            long j4 = j / 1000000;
            if (j4 >= umcVar.V && j4 < umcVar.W) {
                if (umcVar.G == null) {
                    try {
                        initTextEntity(umcVar);
                    } catch (Throwable th) {
                        lf4.g(th, true);
                        return;
                    }
                }
                if (umcVar.X != null) {
                    View view = umcVar.I;
                    if ((view instanceof ww3) && umcVar.J != null && umcVar.G != null) {
                        ww3 ww3Var = (ww3) view;
                        if (ww3Var.B(j4)) {
                            umcVar.G.eraseColor(0);
                            ww3Var.draw(umcVar.J);
                        }
                    }
                }
            } else {
                Bitmap bitmap3 = umcVar.G;
                if (bitmap3 != null && j4 >= umcVar.W) {
                    bitmap3.recycle();
                    umcVar.G = null;
                    return;
                }
                return;
            }
        }
        RLottieNative rLottieNative = umcVar.D;
        if (rLottieNative != null) {
            Bitmap bitmap4 = umcVar.G;
            if (bitmap4 != null && umcVar.Y > 0 && umcVar.Z > 0) {
                rLottieNative.c((int) umcVar.E, bitmap4, true);
                Bitmap bitmap5 = umcVar.G;
                if ((umcVar.b & 8) != 0) {
                    i3 = i;
                } else {
                    i3 = 0;
                }
                applyRoundRadius(umcVar, bitmap5, i3);
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, umcVar.G, 0);
                float f2 = umcVar.E + umcVar.F;
                umcVar.E = f2;
                if (f2 >= umcVar.D.a[0]) {
                    umcVar.E = 0.0f;
                }
                int i4 = this.stickerTexture[0];
                float f3 = umcVar.c;
                float f4 = umcVar.d;
                float f5 = umcVar.f;
                float f6 = umcVar.g;
                float f7 = umcVar.e;
                if ((umcVar.b & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                drawTexture(false, i4, f3, f4, f5, f6, f7, z3);
            }
        } else if (umcVar.K != null) {
            float f8 = umcVar.E;
            int i5 = (int) f8;
            float f9 = 1.0f;
            if (umcVar.a == 5) {
                if (this.isPhoto) {
                    j3 = umcVar.U;
                    j2 = 0;
                } else {
                    j2 = umcVar.R;
                    j3 = (umcVar.T - umcVar.S) + j2;
                }
                long j5 = j / 1000000;
                if (j5 < j2) {
                    f9 = r63.h.getInterpolation(Utilities.i(1.0f - (((float) (j2 - j5)) / 400.0f), 1.0f, 0.0f));
                } else if (j5 > j3) {
                    f9 = r63.h.getInterpolation(Utilities.i(1.0f - (((float) (j5 - j3)) / 400.0f), 1.0f, 0.0f));
                }
                if (f9 > 0.0f) {
                    if (this.isPhoto) {
                        k = Utilities.k(j5, umcVar.U, 0L);
                    } else {
                        k = Utilities.k((j5 - umcVar.R) + umcVar.S, umcVar.U, 0L);
                    }
                    while (!umcVar.L) {
                        int[] iArr = umcVar.K.d;
                        f = 2.0f;
                        if (iArr[3] >= Math.min(k, iArr[4])) {
                            break;
                        }
                        en enVar = umcVar.K;
                        int i6 = enVar.d[3];
                        enVar.r(false);
                        int i7 = umcVar.K.d[3];
                        if (i7 <= i6 && (i7 != 0 || i6 != 0)) {
                            umcVar.L = true;
                            break;
                        }
                    }
                }
                f = 2.0f;
            } else {
                f = 2.0f;
                float f10 = f8 + umcVar.F;
                umcVar.E = f10;
                for (int i8 = (int) f10; i5 != i8; i8--) {
                    umcVar.K.r(true);
                }
            }
            bn bnVar = umcVar.K.w;
            if (bnVar != null) {
                bitmap = bnVar.b;
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                if (umcVar.a == 5) {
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
                        if ((umcVar.b & 8) != 0) {
                            i2 = i;
                        } else {
                            i2 = 0;
                        }
                        applyRoundRadius(umcVar, bitmap8, i2);
                    }
                    bitmap2 = this.stickerBitmap;
                }
                if (bitmap2 != null) {
                    GLES20.glBindTexture(3553, this.stickerTexture[0]);
                    GLUtils.texImage2D(3553, 0, bitmap2, 0);
                    int i9 = this.stickerTexture[0];
                    float f11 = umcVar.c;
                    float f12 = umcVar.d;
                    float f13 = umcVar.f;
                    float f14 = umcVar.g;
                    float f15 = umcVar.e;
                    if ((umcVar.b & 2) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    drawTexture(false, i9, f11, f12, f13, f14, f15, z2);
                }
            }
        } else {
            if (umcVar.G != null) {
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, umcVar.G, 0);
                int i10 = this.stickerTexture[0];
                float f16 = umcVar.c;
                float f17 = umcVar.h;
                float f18 = f16 - (f17 / 2.0f);
                float f19 = umcVar.d;
                float f20 = umcVar.i;
                float f21 = f19 - (f20 / 2.0f);
                float f22 = umcVar.f + f17;
                float f23 = f20 + umcVar.g;
                float f24 = umcVar.e;
                if (umcVar.a == 2 && (umcVar.b & 2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                drawTexture(false, i10, f18, f21, f22, f23, f24, z);
            }
            ArrayList arrayList = umcVar.k;
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i11 = 0; i11 < umcVar.k.size(); i11++) {
                    tmc tmcVar = (tmc) umcVar.k.get(i11);
                    if (tmcVar != null && (umcVar2 = tmcVar.b) != null) {
                        drawEntity(umcVar2, umcVar.l, j);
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
                this.bitmapData[i7] = (((float) zr8.d(d2, d3, d * Math.sin(d2))) * f14) + f15;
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
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.put(fArr).position(0);
        return asFloatBuffer;
    }

    private void initCollagePart(int i, vmc vmcVar) {
        float f;
        an2 an2Var;
        MediaCodecPlayer mediaCodecPlayer;
        AtomicInteger atomicInteger = new AtomicInteger(vmcVar.l);
        AtomicInteger atomicInteger2 = new AtomicInteger(vmcVar.m);
        AtomicInteger atomicInteger3 = new AtomicInteger(0);
        boolean z = vmcVar.b;
        int[] iArr = this.collageTextures;
        if (z) {
            GLES20.glBindTexture(36197, iArr[i]);
            GLES20.glTexParameteri(36197, 10241, 9728);
            GLES20.glTexParameteri(36197, 10240, 9728);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.collageTextures[i]);
            vmcVar.z = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(vmcVar.l, vmcVar.m);
            try {
                mediaCodecPlayer = new MediaCodecPlayer(vmcVar.d, new Surface(vmcVar.z));
                vmcVar.B = mediaCodecPlayer;
            } catch (Exception e) {
                lf4.g(e, true);
                vmcVar.B = null;
                mediaCodecPlayer = null;
            }
            if (mediaCodecPlayer != null) {
                atomicInteger.set(mediaCodecPlayer.getOrientedWidth());
                atomicInteger2.set(vmcVar.B.getOrientedHeight());
                atomicInteger3.set(vmcVar.B.getOrientation());
            } else {
                vmcVar.z.release();
                vmcVar.z = null;
                GLES20.glDeleteTextures(1, this.collageTextures, i);
                GLES20.glGenTextures(1, this.collageTextures, i);
                GLES20.glBindTexture(3553, this.collageTextures[i]);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                en enVar = new en(new File(vmcVar.d), true, 0L, 0, null, null, null, 0L, djc.t0, true, 512, 512, null, 0, true);
                vmcVar.u = enVar;
                if (enVar.y && enVar.f0) {
                    ul4.i("Failed to decode with ffmpeg software codecs");
                    return;
                }
                vmcVar.v = 1000.0f / enVar.d[5];
                Bitmap r = enVar.r(false);
                if (r != null) {
                    GLUtils.texImage2D(3553, 0, r, 0);
                }
                atomicInteger.set(vmcVar.u.getIntrinsicWidth());
                atomicInteger2.set(vmcVar.u.getIntrinsicHeight());
                atomicInteger3.set(vmcVar.u.d[2]);
            }
        } else {
            GLES20.glBindTexture(3553, iArr[i]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inMutable = true;
            Bitmap decodeFile = BitmapFactory.decodeFile(vmcVar.d, options);
            Pair O0 = am.O0(vmcVar.d);
            if (((Integer) O0.first).intValue() != 0 || ((Integer) O0.second).intValue() != 0) {
                Matrix matrix = new Matrix();
                if (((Integer) O0.second).intValue() != 0) {
                    float f2 = -1.0f;
                    if (((Integer) O0.second).intValue() == 1) {
                        f = -1.0f;
                    } else {
                        f = 1.0f;
                    }
                    if (((Integer) O0.second).intValue() != 2) {
                        f2 = 1.0f;
                    }
                    matrix.postScale(f, f2);
                }
                if (((Integer) O0.first).intValue() != 0) {
                    matrix.postRotate(((Integer) O0.first).intValue());
                }
                decodeFile = Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true);
            }
            Bitmap bitmap = decodeFile;
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            atomicInteger.set(bitmap.getWidth());
            atomicInteger2.set(bitmap.getHeight());
        }
        float a = vmcVar.r.a(2.0f) - 1.0f;
        zm2 zm2Var = vmcVar.r;
        zm2 zm2Var2 = vmcVar.r;
        zm2 zm2Var3 = vmcVar.r;
        zm2 zm2Var4 = vmcVar.r;
        int i2 = zm2Var4.a.c;
        int i3 = zm2Var4.c;
        float[] fArr = {a, -(((2.0f / zm2Var.a.c) * zm2Var.c) - 1.0f), zm2Var.b(2.0f) - 1.0f, -(((2.0f / zm2Var2.a.c) * zm2Var2.c) - 1.0f), zm2Var2.a(2.0f) - 1.0f, -(((2.0f / zm2Var3.a.c) * (zm2Var3.c + 1)) - 1.0f), zm2Var3.b(2.0f) - 1.0f, -(((2.0f / i2) * (i3 + 1)) - 1.0f)};
        float f3 = this.transformedWidth / an2Var.d[i3];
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
        vmcVar.s = floats(fArr);
        vmcVar.t = floats(fArr2);
    }

    private void initLinkEntity(umc umcVar) {
        zb6 zb6Var = new zb6(org.telegram.messenger.a.b, umcVar.Q);
        zb6Var.V = true;
        zb6Var.b(djc.t0, umcVar.a0, false);
        boolean e = zb6Var.e();
        byte b = umcVar.b;
        if (e) {
            zb6Var.setPreviewType(b);
        } else {
            zb6Var.c(b, umcVar.l);
        }
        int i = umcVar.q;
        int i2 = zb6Var.f;
        zb6Var.setMaxWidth(i + i2 + i2);
        zb6Var.measure(View.MeasureSpec.makeMeasureSpec(umcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(umcVar.r, 1073741824));
        zb6Var.layout(0, 0, umcVar.q, umcVar.r);
        float f = umcVar.f * this.transformedWidth;
        int i3 = umcVar.q;
        float f2 = f / i3;
        umcVar.G = Bitmap.createBitmap(((int) (i3 * f2)) + 16, ((int) (umcVar.r * f2)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(umcVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f2, f2);
        zb6Var.draw(canvas);
        float f3 = 16.0f * f2;
        umcVar.h = f3 / this.transformedWidth;
        umcVar.i = f3 / this.transformedHeight;
    }

    private void initLocationEntity(umc umcVar) {
        float f;
        float f2;
        byte b = umcVar.a;
        gj6 gj6Var = new gj6(org.telegram.messenger.a.b, umcVar.Q);
        gj6Var.setIsVideo(true);
        gj6Var.setText(umcVar.j);
        gj6Var.e(umcVar.b, umcVar.l);
        if (umcVar.P != null && umcVar.k.isEmpty()) {
            gj6Var.d(djc.t0, umcVar.P.c);
        }
        gj6Var.setMaxWidth(umcVar.q);
        if (umcVar.k.size() == 1) {
            gj6Var.y = true;
            gj6Var.c = true;
            gj6Var.requestLayout();
        }
        gj6Var.measure(View.MeasureSpec.makeMeasureSpec(umcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(umcVar.r, 1073741824));
        gj6Var.layout(0, 0, umcVar.q, umcVar.r);
        float f3 = umcVar.f * this.transformedWidth;
        float f4 = umcVar.q;
        float f5 = f3 / f4;
        umcVar.G = Bitmap.createBitmap(((int) (f4 * f5)) + 16, ((int) (umcVar.r * f5)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(umcVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f5, f5);
        gj6Var.draw(canvas);
        float f6 = 16.0f * f5;
        umcVar.h = f6 / this.transformedWidth;
        umcVar.i = f6 / this.transformedHeight;
        if (umcVar.k.size() == 1) {
            tmc tmcVar = (tmc) umcVar.k.get(0);
            umc umcVar2 = new umc();
            tmcVar.b = umcVar2;
            umcVar2.j = tmcVar.a;
            umcVar2.b = tmcVar.c;
            RectF rectF = new RectF();
            float f7 = gj6Var.J;
            float f8 = gj6Var.d.left + 2.25f;
            float f9 = gj6Var.E;
            float f10 = gj6Var.K;
            float f11 = gj6Var.O;
            float f12 = f9 * 21.33f;
            rectF.set((f8 * f9) + f7, kq1.y(f11, f12, 2.0f, f10), gp9.v(f8, 21.33f, f9, f7), ah4.e(f12, f11, 2.0f, f10));
            float centerX = ((rectF.centerX() / umcVar.q) * umcVar.f) + umcVar.c;
            float f13 = umcVar.d;
            float centerY = rectF.centerY() / umcVar.r;
            float f14 = umcVar.g;
            float f15 = (centerY * f14) + f13;
            if (umcVar.e != 0.0f) {
                float f16 = (umcVar.f / 2.0f) + umcVar.c;
                float f17 = (f14 / 2.0f) + umcVar.d;
                float f18 = this.transformedWidth / this.transformedHeight;
                double d = centerX - f16;
                double d2 = (f15 - f17) / f18;
                f2 = 2.0f;
                float cos = ((float) ((Math.cos(-f) * d) - (Math.sin(-umcVar.e) * d2))) + f16;
                f15 = (((float) zr8.d(-umcVar.e, d2, Math.sin(-umcVar.e) * d)) * f18) + f17;
                centerX = cos;
            } else {
                f2 = 2.0f;
            }
            tmcVar.b.f = (rectF.width() / umcVar.q) * umcVar.f;
            tmcVar.b.g = (rectF.height() / umcVar.r) * umcVar.g;
            umc umcVar3 = tmcVar.b;
            float f19 = umcVar3.f * 1.2f;
            umcVar3.f = f19;
            float f20 = umcVar3.g * 1.2f;
            umcVar3.g = f20;
            umcVar3.c = centerX - (f19 / f2);
            umcVar3.d = f15 - (f20 / f2);
            umcVar3.e = umcVar.e;
            initStickerEntity(umcVar3);
        }
    }

    public void initStickerEntity(umc umcVar) {
        nt6 nt6Var;
        nt6 nt6Var2;
        int i = (int) (umcVar.f * this.transformedWidth);
        umcVar.Y = i;
        int i2 = (int) (umcVar.g * this.transformedHeight);
        umcVar.Z = i2;
        int i3 = 512;
        if (i > 512) {
            i2 = (int) ((i2 / i) * 512.0f);
            umcVar.Z = i2;
            umcVar.Y = 512;
            i = 512;
        }
        if (i2 > 512) {
            i = (int) ((i / i2) * 512.0f);
            umcVar.Y = i;
            umcVar.Z = 512;
        } else {
            i3 = i2;
        }
        byte b = umcVar.b;
        float f = 0.0f;
        if ((b & 1) != 0) {
            if (i > 0 && i3 > 0) {
                umcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(umcVar.j, null, null, null, 0, null);
                umcVar.D = a;
                if (a != null) {
                    f = a.a[1] / this.videoFps;
                }
                umcVar.F = f;
            }
        } else if ((b & 4) != 0) {
            umcVar.L = false;
            en enVar = new en(new File(umcVar.j), true, 0L, 0, null, null, null, 0L, djc.t0, true, 512, 512, null, 0, true);
            umcVar.K = enVar;
            umcVar.F = enVar.d[5] / this.videoFps;
            umcVar.E = 1.0f;
            enVar.r(true);
        } else {
            String str = umcVar.j;
            if (!TextUtils.isEmpty(umcVar.t) && (umcVar.b & 16) != 0) {
                str = umcVar.t;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            if (umcVar.a == 2) {
                options.inMutable = true;
            }
            Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
            umcVar.G = decodeFile;
            if (decodeFile != null && (nt6Var = umcVar.u) != null) {
                decodeFile = Bitmap.createBitmap((int) Math.max(1.0f, nt6Var.e * decodeFile.getWidth()), (int) Math.max(1.0f, umcVar.u.f * umcVar.G.getHeight()), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(decodeFile);
                canvas.translate(decodeFile.getWidth() / 2.0f, decodeFile.getHeight() / 2.0f);
                canvas.rotate(-umcVar.u.z);
                int width = umcVar.G.getWidth();
                int height = umcVar.G.getHeight();
                nt6 nt6Var3 = umcVar.u;
                if (((nt6Var3.z + nt6Var3.k) / 90) % 2 == 1) {
                    width = umcVar.G.getHeight();
                    height = umcVar.G.getWidth();
                }
                nt6 nt6Var4 = umcVar.u;
                float f2 = nt6Var4.e;
                float f3 = nt6Var4.f;
                float f4 = width;
                float f5 = height;
                canvas.clipRect(((-width) * f2) / 2.0f, ((-height) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                float f6 = umcVar.u.c;
                canvas.scale(f6, f6);
                nt6 nt6Var5 = umcVar.u;
                canvas.translate(nt6Var5.a * f4, nt6Var5.b * f5);
                canvas.rotate(umcVar.u.d + nt6Var2.k);
                if (umcVar.u.l) {
                    canvas.scale(-1.0f, 1.0f);
                }
                canvas.rotate(umcVar.u.z);
                canvas.translate((-umcVar.G.getWidth()) / 2.0f, (-umcVar.G.getHeight()) / 2.0f);
                canvas.drawBitmap(umcVar.G, 0.0f, 0.0f, (Paint) null);
                umcVar.G.recycle();
                umcVar.G = decodeFile;
            }
            if (umcVar.a == 2 && decodeFile != null) {
                umcVar.s = am.M(12.0f) / Math.min(umcVar.q, umcVar.r);
                Pair O0 = am.O0(umcVar.j);
                umcVar.e = (float) (umcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                    float f7 = umcVar.c;
                    float f8 = umcVar.f;
                    float f9 = (f8 / 2.0f) + f7;
                    float f10 = umcVar.d;
                    float f11 = umcVar.g;
                    float f12 = (f11 / 2.0f) + f10;
                    float f13 = this.transformedWidth;
                    float f14 = this.transformedHeight;
                    float f15 = (f8 * f13) / f14;
                    float f16 = (f11 * f14) / f13;
                    umcVar.f = f16;
                    umcVar.g = f15;
                    umcVar.c = f9 - (f16 / 2.0f);
                    umcVar.d = f12 - (f15 / 2.0f);
                }
                applyRoundRadius(umcVar, umcVar.G, 0);
            } else if (decodeFile != null) {
                float width2 = decodeFile.getWidth() / umcVar.G.getHeight();
                if (width2 > 1.0f) {
                    float f17 = umcVar.g;
                    float f18 = f17 / width2;
                    umcVar.d = kq1.y(f17, f18, 2.0f, umcVar.d);
                    umcVar.g = f18;
                } else if (width2 < 1.0f) {
                    float f19 = umcVar.f;
                    float f20 = width2 * f19;
                    umcVar.c = kq1.y(f19, f20, 2.0f, umcVar.c);
                    umcVar.f = f20;
                }
            }
        }
    }

    private void initTextEntity(final umc umcVar) {
        int i;
        int i2;
        int i3;
        Typeface b;
        final ww3 ww3Var = new ww3(org.telegram.messenger.a.b);
        ww3Var.getPaint().setAntiAlias(true);
        ww3Var.H = false;
        ww3Var.setBackgroundColor(0);
        ww3Var.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
        c38 c38Var = umcVar.n;
        if (c38Var != null && (b = c38Var.b()) != null) {
            ww3Var.setTypeface(b);
        }
        ww3Var.setTextSize(0, umcVar.m);
        SpannableString spannableString = new SpannableString(umcVar.j);
        ArrayList arrayList = umcVar.k;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            int i5 = i4 + 1;
            final tmc tmcVar = (tmc) arrayList.get(i4);
            if (tmcVar.a != null) {
                umc umcVar2 = new umc();
                tmcVar.b = umcVar2;
                umcVar2.j = tmcVar.a;
                umcVar2.b = tmcVar.c;
                an anVar = new an(0L, 1.0f, ww3Var.getPaint().getFontMetricsInt()) {
                    @Override
                    public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f, int i8, int i9, int i10, Paint paint) {
                        super.draw(canvas, charSequence, i6, i7, f, i8, i9, i10, paint);
                        umc umcVar3 = umcVar;
                        float paddingLeft = ((((this.measuredSize / 2.0f) + (ww3Var.getPaddingLeft() + f)) / umcVar3.q) * umcVar3.f) + umcVar.c;
                        float f2 = umcVar3.d;
                        umc umcVar4 = umcVar;
                        float f3 = umcVar4.g;
                        float paddingTop = (((((i10 - i8) / 2.0f) + (ww3Var.getPaddingTop() + i8)) / umcVar4.r) * f3) + f2;
                        if (umcVar4.e != 0.0f) {
                            float f4 = (umcVar4.f / 2.0f) + umcVar4.c;
                            float f5 = (f3 / 2.0f) + umcVar4.d;
                            float f6 = TextureRenderer.this.transformedWidth / TextureRenderer.this.transformedHeight;
                            double d = paddingLeft - f4;
                            double d2 = (paddingTop - f5) / f6;
                            paddingLeft = ((float) ((Math.cos(-umcVar.e) * d) - (Math.sin(-umcVar.e) * d2))) + f4;
                            paddingTop = (((float) zr8.d(-umcVar.e, d2, Math.sin(-umcVar.e) * d)) * f6) + f5;
                        }
                        umc umcVar5 = tmcVar.b;
                        float f7 = this.measuredSize;
                        umc umcVar6 = umcVar;
                        float f8 = (f7 / umcVar6.q) * umcVar6.f;
                        umcVar5.f = f8;
                        float f9 = (f7 / umcVar6.r) * umcVar6.g;
                        umcVar5.g = f9;
                        umcVar5.c = paddingLeft - (f8 / 2.0f);
                        umcVar5.d = paddingTop - (f9 / 2.0f);
                        umcVar5.e = umcVar6.e;
                        if (umcVar5.G == null) {
                            TextureRenderer.this.initStickerEntity(umcVar5);
                        }
                    }
                };
                int i6 = tmcVar.offset;
                spannableString.setSpan(anVar, i6, tmcVar.length + i6, 33);
            }
            i4 = i5;
        }
        ww3Var.setText(ay3.m(spannableString, ww3Var.getPaint().getFontMetricsInt(), false, null, 0));
        ww3Var.setTextColor(umcVar.l);
        Editable text = ww3Var.getText();
        if (text != null) {
            for (xx3 xx3Var : (xx3[]) text.getSpans(0, text.length(), xx3.class)) {
                xx3Var.b = 0.85f;
            }
        }
        int i7 = umcVar.p;
        if (i7 != 1) {
            if (i7 != 2) {
                i = 19;
            } else {
                i = 21;
            }
        } else {
            i = 17;
        }
        ww3Var.setGravity(i);
        int i8 = umcVar.p;
        if (i8 != 1) {
            boolean z = jh6.a0;
            if (i8 == 2 ? z : !z) {
                i2 = 2;
            } else {
                i2 = 3;
            }
        } else {
            i2 = 4;
        }
        ww3Var.setTextAlignment(i2);
        ww3Var.setHorizontallyScrolling(false);
        ww3Var.setImeOptions(268435456);
        ww3Var.setFocusableInTouchMode(true);
        ww3Var.setInputType(ww3Var.getInputType() | 16384);
        setBreakStrategy(ww3Var);
        byte b2 = umcVar.b;
        int i9 = -1;
        if (b2 == 0) {
            ww3Var.setFrameColor(umcVar.l);
            if (am.B(umcVar.l) >= 0.721f) {
                i9 = -16777216;
            }
            ww3Var.setTextColor(i9);
        } else if (b2 == 1) {
            if (am.B(umcVar.l) >= 0.25f) {
                i3 = -1728053248;
            } else {
                i3 = -1711276033;
            }
            ww3Var.setFrameColor(i3);
            ww3Var.setTextColor(umcVar.l);
        } else if (b2 == 2) {
            if (am.B(umcVar.l) >= 0.25f) {
                i9 = -16777216;
            }
            ww3Var.setFrameColor(i9);
            ww3Var.setTextColor(umcVar.l);
        } else if (b2 == 3) {
            ww3Var.setFrameColor(0);
            ww3Var.setTextColor(umcVar.l);
        }
        if (umcVar.a == 11) {
            ww3Var.setMaxLines(3);
            vd1.v(ww3Var, umcVar.b);
        }
        ww3Var.measure(View.MeasureSpec.makeMeasureSpec(umcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(umcVar.r, 1073741824));
        ww3Var.layout(0, 0, umcVar.q, umcVar.r);
        umcVar.G = Bitmap.createBitmap(umcVar.q, umcVar.r, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(umcVar.G);
        if (umcVar.a == 11 && umcVar.X != null) {
            ww3Var.setTallFrame(true);
            ww3Var.setSpokenWords(umcVar.X);
            ww3Var.B(umcVar.V);
            umcVar.I = ww3Var;
            umcVar.J = canvas;
        }
        ww3Var.draw(canvas);
    }

    private boolean isCollage() {
        if (this.collageParts != null) {
            return true;
        }
        return false;
    }

    private void stepCollagePart(int i, vmc vmcVar, long j) {
        boolean z;
        en enVar;
        float f;
        Bitmap r;
        long j2;
        long j3 = (j / 1000000) - vmcVar.f;
        float f2 = vmcVar.k;
        long j4 = vmcVar.o;
        long k = Utilities.k(j3, f2 * ((float) j4), vmcVar.j * ((float) j4));
        MediaCodecPlayer mediaCodecPlayer = vmcVar.B;
        if (mediaCodecPlayer != null) {
            mediaCodecPlayer.ensure(k);
            vmcVar.z.updateTexImage();
            return;
        }
        en enVar2 = vmcVar.u;
        if (enVar2 != null) {
            int i2 = enVar2.d[3];
            if (i2 <= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((k < i2 || (z && k > 1000)) && enVar2.e0 != null) {
                enVar2.e0.g(k, true);
            }
            do {
                enVar = vmcVar.u;
                int i3 = enVar.d[3];
                f = (float) k;
                if ((vmcVar.v * 2.0f) + i3 >= f) {
                    break;
                }
                j2 = i3;
                if (enVar.e0 != null) {
                    enVar.e0.c(null, false, enVar.h0, enVar.i0, false);
                }
                enVar = vmcVar.u;
            } while (enVar.d[3] != j2);
            if ((z || f > enVar.d[3] - (vmcVar.v / 2.0f)) && (r = enVar.r(false)) != null) {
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
            if (o21.a && this.firstFrame) {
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
                lf4.b("stMatrix = " + ((Object) sb));
                this.firstFrame = false;
            } else {
                i = 33985;
            }
            if (this.blendEnabled) {
                GLES20.glDisable(3042);
                this.blendEnabled = false;
            }
            gj4 gj4Var = this.filterShaders;
            if (gj4Var != null) {
                gj4Var.P0 = this.mSTMatrix;
                gj4Var.W0 = false;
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
                gj4 gj4Var2 = this.filterShaders;
                if (gj4Var2 != null) {
                    i8 = gj4Var2.g(i6 ^ 1);
                    gj4 gj4Var3 = this.filterShaders;
                    int i18 = gj4Var3.X0;
                    i10 = gj4Var3.Y0;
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
        GLES20.glFinish();
    }

    public int getTextureId() {
        return this.mTextureID;
    }

    public void release() {
        ArrayList<umc> arrayList = this.mediaEntities;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                umc umcVar = this.mediaEntities.get(i);
                RLottieNative rLottieNative = umcVar.D;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                en enVar = umcVar.K;
                if (enVar != null) {
                    enVar.u();
                }
                View view = umcVar.I;
                if (view instanceof mw3) {
                    mw3 mw3Var = (mw3) view;
                    an.release(mw3Var, mw3Var.F);
                }
                Bitmap bitmap = umcVar.G;
                if (bitmap != null) {
                    bitmap.recycle();
                    umcVar.G = null;
                }
            }
        }
        ArrayList<vmc> arrayList2 = this.collageParts;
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

    public void setBreakStrategy(ww3 ww3Var) {
        ww3Var.setBreakStrategy(0);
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
