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
    private ArrayList<caf> collageParts;
    private int[] collageTextures;
    private final nu6 cropState;
    private FloatBuffer croppedTextureBuffer;
    private ArrayList<cn> emojiDrawables;
    private pk4 filterShaders;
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
    private ArrayList<baf> mediaEntities;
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

    public TextureRenderer(defpackage.wu6 r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.util.ArrayList<defpackage.baf> r34, defpackage.nu6 r35, int r36, int r37, int r38, int r39, int r40, float r41, boolean r42, java.lang.Integer r43, java.lang.Integer r44, defpackage.jgb r45, org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r46) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.TextureRenderer.<init>(wu6, java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, nu6, int, int, int, int, int, float, boolean, java.lang.Integer, java.lang.Integer, jgb, org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams):void");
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
                    this.path.setFillType(Path.FillType.INVERSE_WINDING);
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

    private int createProgram(String str, String str2, boolean z) {
        int h;
        int glCreateProgram;
        int h2;
        int glCreateProgram2;
        if (z) {
            int h3 = pk4.h(35633, str);
            if (h3 == 0 || (h2 = pk4.h(35632, str2)) == 0 || (glCreateProgram2 = GLES20.glCreateProgram()) == 0) {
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
        int h4 = pk4.h(35633, str);
        if (h4 == 0 || (h = pk4.h(35632, str2)) == 0 || (glCreateProgram = GLES20.glCreateProgram()) == 0) {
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

    private void destroyCollagePart(int i, caf cafVar) {
        if (cafVar != null) {
            rn rnVar = cafVar.u;
            if (rnVar != null) {
                rnVar.u();
                cafVar.u = null;
            }
            MediaCodecPlayer mediaCodecPlayer = cafVar.B;
            if (mediaCodecPlayer != null) {
                mediaCodecPlayer.release();
                cafVar.B = null;
            }
            SurfaceTexture surfaceTexture = cafVar.z;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                cafVar.z = null;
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

    private void drawCollagePart(int i, caf cafVar, long j) {
        if (cafVar.B != null && cafVar.b) {
            GLES20.glUseProgram(this.simpleShaderProgramOES);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(36197, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandleOES, 3);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandleOES);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandleOES, 2, 5126, false, 8, (Buffer) cafVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandleOES);
            GLES20.glVertexAttribPointer(this.simplePositionHandleOES, 2, 5126, false, 8, (Buffer) cafVar.s);
        } else {
            GLES20.glUseProgram(this.simpleShaderProgram);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandle, 2);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) cafVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
            GLES20.glVertexAttribPointer(this.simplePositionHandle, 2, 5126, false, 8, (Buffer) cafVar.s);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void drawEntity(baf bafVar, int i, long j) {
        baf bafVar2;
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
        if (bafVar.a == 11) {
            long j4 = j / 1000000;
            if (j4 >= bafVar.V && j4 < bafVar.W) {
                if (bafVar.G == null) {
                    try {
                        initTextEntity(bafVar);
                    } catch (Throwable th) {
                        tg4.g(th, true);
                        return;
                    }
                }
                if (bafVar.X != null) {
                    View view = bafVar.I;
                    if ((view instanceof ay3) && bafVar.J != null && bafVar.G != null) {
                        ay3 ay3Var = (ay3) view;
                        if (ay3Var.B(j4)) {
                            bafVar.G.eraseColor(0);
                            ay3Var.draw(bafVar.J);
                        }
                    }
                }
            } else {
                Bitmap bitmap3 = bafVar.G;
                if (bitmap3 != null && j4 >= bafVar.W) {
                    bitmap3.recycle();
                    bafVar.G = null;
                    return;
                }
                return;
            }
        }
        RLottieNative rLottieNative = bafVar.D;
        if (rLottieNative != null) {
            Bitmap bitmap4 = bafVar.G;
            if (bitmap4 != null && bafVar.Y > 0 && bafVar.Z > 0) {
                rLottieNative.c((int) bafVar.E, bitmap4, true);
                Bitmap bitmap5 = bafVar.G;
                if ((bafVar.b & 8) != 0) {
                    i3 = i;
                } else {
                    i3 = 0;
                }
                applyRoundRadius(bafVar, bitmap5, i3);
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, bafVar.G, 0);
                float f2 = bafVar.E + bafVar.F;
                bafVar.E = f2;
                if (f2 >= bafVar.D.a[0]) {
                    bafVar.E = 0.0f;
                }
                int i4 = this.stickerTexture[0];
                float f3 = bafVar.c;
                float f4 = bafVar.d;
                float f5 = bafVar.f;
                float f6 = bafVar.g;
                float f7 = bafVar.e;
                if ((bafVar.b & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                drawTexture(false, i4, f3, f4, f5, f6, f7, z3);
            }
        } else if (bafVar.K != null) {
            float f8 = bafVar.E;
            int i5 = (int) f8;
            float f9 = 1.0f;
            if (bafVar.a == 5) {
                if (this.isPhoto) {
                    j3 = bafVar.U;
                    j2 = 0;
                } else {
                    j2 = bafVar.R;
                    j3 = (bafVar.T - bafVar.S) + j2;
                }
                long j5 = j / 1000000;
                if (j5 < j2) {
                    f9 = h63.h.getInterpolation(Utilities.i(1.0f - (((float) (j2 - j5)) / 400.0f), 1.0f, 0.0f));
                } else if (j5 > j3) {
                    f9 = h63.h.getInterpolation(Utilities.i(1.0f - (((float) (j5 - j3)) / 400.0f), 1.0f, 0.0f));
                }
                if (f9 > 0.0f) {
                    if (this.isPhoto) {
                        k = Utilities.k(j5, bafVar.U, 0L);
                    } else {
                        k = Utilities.k((j5 - bafVar.R) + bafVar.S, bafVar.U, 0L);
                    }
                    while (!bafVar.L) {
                        int[] iArr = bafVar.K.d;
                        f = 2.0f;
                        if (iArr[3] >= Math.min(k, iArr[4])) {
                            break;
                        }
                        rn rnVar = bafVar.K;
                        int i6 = rnVar.d[3];
                        rnVar.r(false);
                        int i7 = bafVar.K.d[3];
                        if (i7 <= i6 && (i7 != 0 || i6 != 0)) {
                            bafVar.L = true;
                            break;
                        }
                    }
                }
                f = 2.0f;
            } else {
                f = 2.0f;
                float f10 = f8 + bafVar.F;
                bafVar.E = f10;
                for (int i8 = (int) f10; i5 != i8; i8--) {
                    bafVar.K.r(true);
                }
            }
            on onVar = bafVar.K.w;
            if (onVar != null) {
                bitmap = onVar.b;
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                if (bafVar.a == 5) {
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
                        if ((bafVar.b & 8) != 0) {
                            i2 = i;
                        } else {
                            i2 = 0;
                        }
                        applyRoundRadius(bafVar, bitmap8, i2);
                    }
                    bitmap2 = this.stickerBitmap;
                }
                if (bitmap2 != null) {
                    GLES20.glBindTexture(3553, this.stickerTexture[0]);
                    GLUtils.texImage2D(3553, 0, bitmap2, 0);
                    int i9 = this.stickerTexture[0];
                    float f11 = bafVar.c;
                    float f12 = bafVar.d;
                    float f13 = bafVar.f;
                    float f14 = bafVar.g;
                    float f15 = bafVar.e;
                    if ((bafVar.b & 2) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    drawTexture(false, i9, f11, f12, f13, f14, f15, z2);
                }
            }
        } else {
            if (bafVar.G != null) {
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, bafVar.G, 0);
                int i10 = this.stickerTexture[0];
                float f16 = bafVar.c;
                float f17 = bafVar.h;
                float f18 = f16 - (f17 / 2.0f);
                float f19 = bafVar.d;
                float f20 = bafVar.i;
                float f21 = f19 - (f20 / 2.0f);
                float f22 = bafVar.f + f17;
                float f23 = f20 + bafVar.g;
                float f24 = bafVar.e;
                if (bafVar.a == 2 && (bafVar.b & 2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                drawTexture(false, i10, f18, f21, f22, f23, f24, z);
            }
            ArrayList arrayList = bafVar.k;
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i11 = 0; i11 < bafVar.k.size(); i11++) {
                    aaf aafVar = (aaf) bafVar.k.get(i11);
                    if (aafVar != null && (bafVar2 = aafVar.b) != null) {
                        drawEntity(bafVar2, bafVar.l, j);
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
                this.bitmapData[i7] = (((float) vs8.d(d2, d3, d * Math.sin(d2))) * f14) + f15;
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

    private void initCollagePart(int i, caf cafVar) {
        float f;
        um2 um2Var;
        MediaCodecPlayer mediaCodecPlayer;
        AtomicInteger atomicInteger = new AtomicInteger(cafVar.l);
        AtomicInteger atomicInteger2 = new AtomicInteger(cafVar.m);
        AtomicInteger atomicInteger3 = new AtomicInteger(0);
        boolean z = cafVar.b;
        int[] iArr = this.collageTextures;
        if (z) {
            GLES20.glBindTexture(36197, iArr[i]);
            GLES20.glTexParameteri(36197, 10241, 9728);
            GLES20.glTexParameteri(36197, 10240, 9728);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.collageTextures[i]);
            cafVar.z = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(cafVar.l, cafVar.m);
            try {
                mediaCodecPlayer = new MediaCodecPlayer(cafVar.d, new Surface(cafVar.z));
                cafVar.B = mediaCodecPlayer;
            } catch (Exception e) {
                tg4.g(e, true);
                cafVar.B = null;
                mediaCodecPlayer = null;
            }
            if (mediaCodecPlayer != null) {
                atomicInteger.set(mediaCodecPlayer.getOrientedWidth());
                atomicInteger2.set(cafVar.B.getOrientedHeight());
                atomicInteger3.set(cafVar.B.getOrientation());
            } else {
                cafVar.z.release();
                cafVar.z = null;
                GLES20.glDeleteTextures(1, this.collageTextures, i);
                GLES20.glGenTextures(1, this.collageTextures, i);
                GLES20.glBindTexture(3553, this.collageTextures[i]);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                rn rnVar = new rn(new File(cafVar.d), true, 0L, 0, null, null, null, 0L, b6f.w0, true, 512, 512, null, 0, true);
                cafVar.u = rnVar;
                if (rnVar.y && rnVar.i0) {
                    fn4.g("Failed to decode with ffmpeg software codecs");
                    return;
                }
                cafVar.v = 1000.0f / rnVar.d[5];
                Bitmap r = rnVar.r(false);
                if (r != null) {
                    GLUtils.texImage2D(3553, 0, r, 0);
                }
                atomicInteger.set(cafVar.u.getIntrinsicWidth());
                atomicInteger2.set(cafVar.u.getIntrinsicHeight());
                atomicInteger3.set(cafVar.u.d[2]);
            }
        } else {
            GLES20.glBindTexture(3553, iArr[i]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inMutable = true;
            Bitmap decodeFile = BitmapFactory.decodeFile(cafVar.d, options);
            Pair P0 = nm.P0(cafVar.d);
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
        float a = cafVar.r.a(2.0f) - 1.0f;
        tm2 tm2Var = cafVar.r;
        tm2 tm2Var2 = cafVar.r;
        tm2 tm2Var3 = cafVar.r;
        tm2 tm2Var4 = cafVar.r;
        int i2 = tm2Var4.a.c;
        int i3 = tm2Var4.c;
        float[] fArr = {a, -(((2.0f / tm2Var.a.c) * tm2Var.c) - 1.0f), tm2Var.b(2.0f) - 1.0f, -(((2.0f / tm2Var2.a.c) * tm2Var2.c) - 1.0f), tm2Var2.a(2.0f) - 1.0f, -(((2.0f / tm2Var3.a.c) * (tm2Var3.c + 1)) - 1.0f), tm2Var3.b(2.0f) - 1.0f, -(((2.0f / i2) * (i3 + 1)) - 1.0f)};
        float f3 = this.transformedWidth / um2Var.d[i3];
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
        cafVar.s = floats(fArr);
        cafVar.t = floats(fArr2);
    }

    private void initLinkEntity(baf bafVar) {
        cd6 cd6Var = new cd6(org.telegram.messenger.a.b, bafVar.Q);
        cd6Var.b0 = true;
        cd6Var.b(b6f.w0, bafVar.a0, false);
        boolean e = cd6Var.e();
        byte b = bafVar.b;
        if (e) {
            cd6Var.setPreviewType(b);
        } else {
            cd6Var.c(b, bafVar.l);
        }
        int i = bafVar.q;
        int i2 = cd6Var.f;
        cd6Var.setMaxWidth(i + i2 + i2);
        cd6Var.measure(View.MeasureSpec.makeMeasureSpec(bafVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(bafVar.r, 1073741824));
        cd6Var.layout(0, 0, bafVar.q, bafVar.r);
        float f = bafVar.f * this.transformedWidth;
        int i3 = bafVar.q;
        float f2 = f / i3;
        bafVar.G = Bitmap.createBitmap(((int) (i3 * f2)) + 16, ((int) (bafVar.r * f2)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bafVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f2, f2);
        cd6Var.draw(canvas);
        float f3 = 16.0f * f2;
        bafVar.h = f3 / this.transformedWidth;
        bafVar.i = f3 / this.transformedHeight;
    }

    private void initLocationEntity(baf bafVar) {
        float f;
        float f2;
        byte b = bafVar.a;
        hk6 hk6Var = new hk6(org.telegram.messenger.a.b, bafVar.Q);
        hk6Var.setIsVideo(true);
        hk6Var.setText(bafVar.j);
        hk6Var.e(bafVar.b, bafVar.l);
        if (bafVar.P != null && bafVar.k.isEmpty()) {
            hk6Var.d(b6f.w0, bafVar.P.c);
        }
        hk6Var.setMaxWidth(bafVar.q);
        if (bafVar.k.size() == 1) {
            hk6Var.y = true;
            hk6Var.c = true;
            hk6Var.requestLayout();
        }
        hk6Var.measure(View.MeasureSpec.makeMeasureSpec(bafVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(bafVar.r, 1073741824));
        hk6Var.layout(0, 0, bafVar.q, bafVar.r);
        float f3 = bafVar.f * this.transformedWidth;
        float f4 = bafVar.q;
        float f5 = f3 / f4;
        bafVar.G = Bitmap.createBitmap(((int) (f4 * f5)) + 16, ((int) (bafVar.r * f5)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bafVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f5, f5);
        hk6Var.draw(canvas);
        float f6 = 16.0f * f5;
        bafVar.h = f6 / this.transformedWidth;
        bafVar.i = f6 / this.transformedHeight;
        if (bafVar.k.size() == 1) {
            aaf aafVar = (aaf) bafVar.k.get(0);
            baf bafVar2 = new baf();
            aafVar.b = bafVar2;
            bafVar2.j = aafVar.a;
            bafVar2.b = aafVar.c;
            RectF rectF = new RectF();
            float f7 = hk6Var.M;
            float f8 = hk6Var.d.left + 2.25f;
            float f9 = hk6Var.H;
            float f10 = hk6Var.N;
            float f11 = hk6Var.R;
            float f12 = f9 * 21.33f;
            rectF.set((f8 * f9) + f7, mq1.x(f11, f12, 2.0f, f10), emb.g(f8, 21.33f, f9, f7), rh4.x(f12, f11, 2.0f, f10));
            float centerX = ((rectF.centerX() / bafVar.q) * bafVar.f) + bafVar.c;
            float f13 = bafVar.d;
            float centerY = rectF.centerY() / bafVar.r;
            float f14 = bafVar.g;
            float f15 = (centerY * f14) + f13;
            if (bafVar.e != 0.0f) {
                float f16 = (bafVar.f / 2.0f) + bafVar.c;
                float f17 = (f14 / 2.0f) + bafVar.d;
                float f18 = this.transformedWidth / this.transformedHeight;
                double d = centerX - f16;
                double d2 = (f15 - f17) / f18;
                f2 = 2.0f;
                float cos = ((float) ((Math.cos(-f) * d) - (Math.sin(-bafVar.e) * d2))) + f16;
                f15 = (((float) vs8.d(-bafVar.e, d2, Math.sin(-bafVar.e) * d)) * f18) + f17;
                centerX = cos;
            } else {
                f2 = 2.0f;
            }
            aafVar.b.f = (rectF.width() / bafVar.q) * bafVar.f;
            aafVar.b.g = (rectF.height() / bafVar.r) * bafVar.g;
            baf bafVar3 = aafVar.b;
            float f19 = bafVar3.f * 1.2f;
            bafVar3.f = f19;
            float f20 = bafVar3.g * 1.2f;
            bafVar3.g = f20;
            bafVar3.c = centerX - (f19 / f2);
            bafVar3.d = f15 - (f20 / f2);
            bafVar3.e = bafVar.e;
            initStickerEntity(bafVar3);
        }
    }

    public void initStickerEntity(baf bafVar) {
        nu6 nu6Var;
        nu6 nu6Var2;
        int i = (int) (bafVar.f * this.transformedWidth);
        bafVar.Y = i;
        int i2 = (int) (bafVar.g * this.transformedHeight);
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
        float f = 0.0f;
        if ((b & 1) != 0) {
            if (i > 0 && i3 > 0) {
                bafVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(bafVar.j, null, null, null, 0, null);
                bafVar.D = a;
                if (a != null) {
                    f = a.a[1] / this.videoFps;
                }
                bafVar.F = f;
            }
        } else if ((b & 4) != 0) {
            bafVar.L = false;
            rn rnVar = new rn(new File(bafVar.j), true, 0L, 0, null, null, null, 0L, b6f.w0, true, 512, 512, null, 0, true);
            bafVar.K = rnVar;
            bafVar.F = rnVar.d[5] / this.videoFps;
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
            if (decodeFile != null && (nu6Var = bafVar.u) != null) {
                decodeFile = Bitmap.createBitmap((int) Math.max(1.0f, nu6Var.e * decodeFile.getWidth()), (int) Math.max(1.0f, bafVar.u.f * bafVar.G.getHeight()), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(decodeFile);
                canvas.translate(decodeFile.getWidth() / 2.0f, decodeFile.getHeight() / 2.0f);
                canvas.rotate(-bafVar.u.z);
                int width = bafVar.G.getWidth();
                int height = bafVar.G.getHeight();
                nu6 nu6Var3 = bafVar.u;
                if (((nu6Var3.z + nu6Var3.k) / 90) % 2 == 1) {
                    width = bafVar.G.getHeight();
                    height = bafVar.G.getWidth();
                }
                nu6 nu6Var4 = bafVar.u;
                float f2 = nu6Var4.e;
                float f3 = nu6Var4.f;
                float f4 = width;
                float f5 = height;
                canvas.clipRect(((-width) * f2) / 2.0f, ((-height) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                float f6 = bafVar.u.c;
                canvas.scale(f6, f6);
                nu6 nu6Var5 = bafVar.u;
                canvas.translate(nu6Var5.a * f4, nu6Var5.b * f5);
                canvas.rotate(bafVar.u.d + nu6Var2.k);
                if (bafVar.u.l) {
                    canvas.scale(-1.0f, 1.0f);
                }
                canvas.rotate(bafVar.u.z);
                canvas.translate((-bafVar.G.getWidth()) / 2.0f, (-bafVar.G.getHeight()) / 2.0f);
                canvas.drawBitmap(bafVar.G, 0.0f, 0.0f, (Paint) null);
                bafVar.G.recycle();
                bafVar.G = decodeFile;
            }
            if (bafVar.a == 2 && decodeFile != null) {
                bafVar.s = nm.M(12.0f) / Math.min(bafVar.q, bafVar.r);
                Pair P0 = nm.P0(bafVar.j);
                bafVar.e = (float) (bafVar.e - Math.toRadians(((Integer) P0.first).intValue()));
                if ((((Integer) P0.first).intValue() / 90) % 2 == 1) {
                    float f7 = bafVar.c;
                    float f8 = bafVar.f;
                    float f9 = (f8 / 2.0f) + f7;
                    float f10 = bafVar.d;
                    float f11 = bafVar.g;
                    float f12 = (f11 / 2.0f) + f10;
                    float f13 = this.transformedWidth;
                    float f14 = this.transformedHeight;
                    float f15 = (f8 * f13) / f14;
                    float f16 = (f11 * f14) / f13;
                    bafVar.f = f16;
                    bafVar.g = f15;
                    bafVar.c = f9 - (f16 / 2.0f);
                    bafVar.d = f12 - (f15 / 2.0f);
                }
                applyRoundRadius(bafVar, bafVar.G, 0);
            } else if (decodeFile != null) {
                float width2 = decodeFile.getWidth() / bafVar.G.getHeight();
                if (width2 > 1.0f) {
                    float f17 = bafVar.g;
                    float f18 = f17 / width2;
                    bafVar.d = mq1.x(f17, f18, 2.0f, bafVar.d);
                    bafVar.g = f18;
                } else if (width2 < 1.0f) {
                    float f19 = bafVar.f;
                    float f20 = width2 * f19;
                    bafVar.c = mq1.x(f19, f20, 2.0f, bafVar.c);
                    bafVar.f = f20;
                }
            }
        }
    }

    private void initTextEntity(final baf bafVar) {
        int i;
        int i2;
        int i3;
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
                            float f6 = TextureRenderer.this.transformedWidth / TextureRenderer.this.transformedHeight;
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
                            TextureRenderer.this.initStickerEntity(bafVar5);
                        }
                    }
                };
                int i6 = aafVar.offset;
                spannableString.setSpan(nnVar, i6, aafVar.length + i6, 33);
            }
            i4 = i5;
        }
        ay3Var.setText(nz3.m(spannableString, ay3Var.getPaint().getFontMetricsInt(), false, null, 0));
        ay3Var.setTextColor(bafVar.l);
        Editable text = ay3Var.getText();
        if (text != null) {
            for (kz3 kz3Var : (kz3[]) text.getSpans(0, text.length(), kz3.class)) {
                kz3Var.b = 0.85f;
            }
        }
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
        if (bafVar.a == 11) {
            ay3Var.setMaxLines(3);
            ae1.v(ay3Var, bafVar.b);
        }
        ay3Var.measure(View.MeasureSpec.makeMeasureSpec(bafVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(bafVar.r, 1073741824));
        ay3Var.layout(0, 0, bafVar.q, bafVar.r);
        bafVar.G = Bitmap.createBitmap(bafVar.q, bafVar.r, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bafVar.G);
        if (bafVar.a == 11 && bafVar.X != null) {
            ay3Var.setTallFrame(true);
            ay3Var.setSpokenWords(bafVar.X);
            ay3Var.B(bafVar.V);
            bafVar.I = ay3Var;
            bafVar.J = canvas;
        }
        ay3Var.draw(canvas);
    }

    private boolean isCollage() {
        if (this.collageParts != null) {
            return true;
        }
        return false;
    }

    private void stepCollagePart(int i, caf cafVar, long j) {
        boolean z;
        rn rnVar;
        float f;
        Bitmap r;
        long j2;
        long j3 = (j / 1000000) - cafVar.f;
        float f2 = cafVar.k;
        long j4 = cafVar.o;
        long k = Utilities.k(j3, f2 * ((float) j4), cafVar.j * ((float) j4));
        MediaCodecPlayer mediaCodecPlayer = cafVar.B;
        if (mediaCodecPlayer != null) {
            mediaCodecPlayer.ensure(k);
            cafVar.z.updateTexImage();
            return;
        }
        rn rnVar2 = cafVar.u;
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
                rnVar = cafVar.u;
                int i3 = rnVar.d[3];
                f = (float) k;
                if ((cafVar.v * 2.0f) + i3 >= f) {
                    break;
                }
                j2 = i3;
                if (rnVar.h0 != null) {
                    rnVar.h0.c(null, false, rnVar.k0, rnVar.l0, false);
                }
                rnVar = cafVar.u;
            } while (rnVar.d[3] != j2);
            if ((z || f > rnVar.d[3] - (cafVar.v / 2.0f)) && (r = rnVar.r(false)) != null) {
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
            if (y21.a && this.firstFrame) {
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
                tg4.b("stMatrix = " + ((Object) sb));
                this.firstFrame = false;
            } else {
                i = 33985;
            }
            if (this.blendEnabled) {
                GLES20.glDisable(3042);
                this.blendEnabled = false;
            }
            pk4 pk4Var = this.filterShaders;
            if (pk4Var != null) {
                pk4Var.P0 = this.mSTMatrix;
                pk4Var.W0 = false;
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
                pk4 pk4Var2 = this.filterShaders;
                if (pk4Var2 != null) {
                    i8 = pk4Var2.g(i6 ^ 1);
                    pk4 pk4Var3 = this.filterShaders;
                    int i18 = pk4Var3.X0;
                    i10 = pk4Var3.Y0;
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
        ArrayList<baf> arrayList = this.mediaEntities;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                baf bafVar = this.mediaEntities.get(i);
                RLottieNative rLottieNative = bafVar.D;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                rn rnVar = bafVar.K;
                if (rnVar != null) {
                    rnVar.u();
                }
                View view = bafVar.I;
                if (view instanceof rx3) {
                    rx3 rx3Var = (rx3) view;
                    nn.release(rx3Var, rx3Var.I);
                }
                Bitmap bitmap = bafVar.G;
                if (bitmap != null) {
                    bitmap.recycle();
                    bafVar.G = null;
                }
            }
        }
        ArrayList<caf> arrayList2 = this.collageParts;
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

    public void setBreakStrategy(ay3 ay3Var) {
        ay3Var.setBreakStrategy(0);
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
