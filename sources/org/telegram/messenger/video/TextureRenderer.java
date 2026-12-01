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
    private jm0 blur;
    private int blurBlurImageHandle;
    private int blurInputTexCoordHandle;
    private int blurMaskImageHandle;
    private String blurPath;
    private int blurPositionHandle;
    private int blurShaderProgram;
    private int[] blurTexture;
    private FloatBuffer blurVerticesBuffer;
    private ArrayList<ujc> collageParts;
    private int[] collageTextures;
    private final jr6 cropState;
    private FloatBuffer croppedTextureBuffer;
    private ArrayList<vl> emojiDrawables;
    private uh4 filterShaders;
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
    private ArrayList<tjc> mediaEntities;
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

    public TextureRenderer(defpackage.tr6 r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.util.ArrayList<defpackage.tjc> r34, defpackage.jr6 r35, int r36, int r37, int r38, int r39, int r40, float r41, boolean r42, java.lang.Integer r43, java.lang.Integer r44, defpackage.cdb r45, org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r46) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.TextureRenderer.<init>(tr6, java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, jr6, int, int, int, int, int, float, boolean, java.lang.Integer, java.lang.Integer, cdb, org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams):void");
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

    private int createProgram(String str, String str2, boolean z) {
        int h;
        int glCreateProgram;
        int h2;
        int glCreateProgram2;
        if (z) {
            int h3 = uh4.h(35633, str);
            if (h3 == 0 || (h2 = uh4.h(35632, str2)) == 0 || (glCreateProgram2 = GLES20.glCreateProgram()) == 0) {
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
        int h4 = uh4.h(35633, str);
        if (h4 == 0 || (h = uh4.h(35632, str2)) == 0 || (glCreateProgram = GLES20.glCreateProgram()) == 0) {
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

    private void destroyCollagePart(int i, ujc ujcVar) {
        if (ujcVar != null) {
            km kmVar = ujcVar.u;
            if (kmVar != null) {
                kmVar.u();
                ujcVar.u = null;
            }
            MediaCodecPlayer mediaCodecPlayer = ujcVar.B;
            if (mediaCodecPlayer != null) {
                mediaCodecPlayer.release();
                ujcVar.B = null;
            }
            SurfaceTexture surfaceTexture = ujcVar.z;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                ujcVar.z = null;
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

    private void drawCollagePart(int i, ujc ujcVar, long j) {
        if (ujcVar.B != null && ujcVar.b) {
            GLES20.glUseProgram(this.simpleShaderProgramOES);
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(36197, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandleOES, 3);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandleOES);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandleOES, 2, 5126, false, 8, (Buffer) ujcVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandleOES);
            GLES20.glVertexAttribPointer(this.simplePositionHandleOES, 2, 5126, false, 8, (Buffer) ujcVar.s);
        } else {
            GLES20.glUseProgram(this.simpleShaderProgram);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.collageTextures[i]);
            GLES20.glUniform1i(this.simpleSourceImageHandle, 2);
            GLES20.glEnableVertexAttribArray(this.simpleInputTexCoordHandle);
            GLES20.glVertexAttribPointer(this.simpleInputTexCoordHandle, 2, 5126, false, 8, (Buffer) ujcVar.t);
            GLES20.glEnableVertexAttribArray(this.simplePositionHandle);
            GLES20.glVertexAttribPointer(this.simplePositionHandle, 2, 5126, false, 8, (Buffer) ujcVar.s);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void drawEntity(tjc tjcVar, int i, long j) {
        tjc tjcVar2;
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
        if (tjcVar.a == 11) {
            long j4 = j / 1000000;
            if (j4 >= tjcVar.V && j4 < tjcVar.W) {
                if (tjcVar.G == null) {
                    try {
                        initTextEntity(tjcVar);
                    } catch (Throwable th) {
                        zd4.g(th, true);
                        return;
                    }
                }
                if (tjcVar.X != null) {
                    View view = tjcVar.I;
                    if ((view instanceof uv3) && tjcVar.J != null && tjcVar.G != null) {
                        uv3 uv3Var = (uv3) view;
                        if (uv3Var.A(j4)) {
                            tjcVar.G.eraseColor(0);
                            uv3Var.draw(tjcVar.J);
                        }
                    }
                }
            } else {
                Bitmap bitmap3 = tjcVar.G;
                if (bitmap3 != null && j4 >= tjcVar.W) {
                    bitmap3.recycle();
                    tjcVar.G = null;
                    return;
                }
                return;
            }
        }
        RLottieNative rLottieNative = tjcVar.D;
        if (rLottieNative != null) {
            Bitmap bitmap4 = tjcVar.G;
            if (bitmap4 != null && tjcVar.Y > 0 && tjcVar.Z > 0) {
                rLottieNative.c((int) tjcVar.E, bitmap4, true);
                Bitmap bitmap5 = tjcVar.G;
                if ((tjcVar.b & 8) != 0) {
                    i3 = i;
                } else {
                    i3 = 0;
                }
                applyRoundRadius(tjcVar, bitmap5, i3);
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, tjcVar.G, 0);
                float f2 = tjcVar.E + tjcVar.F;
                tjcVar.E = f2;
                if (f2 >= tjcVar.D.a[0]) {
                    tjcVar.E = 0.0f;
                }
                int i4 = this.stickerTexture[0];
                float f3 = tjcVar.c;
                float f4 = tjcVar.d;
                float f5 = tjcVar.f;
                float f6 = tjcVar.g;
                float f7 = tjcVar.e;
                if ((tjcVar.b & 2) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                drawTexture(false, i4, f3, f4, f5, f6, f7, z3);
            }
        } else if (tjcVar.K != null) {
            float f8 = tjcVar.E;
            int i5 = (int) f8;
            float f9 = 1.0f;
            if (tjcVar.a == 5) {
                if (this.isPhoto) {
                    j3 = tjcVar.U;
                    j2 = 0;
                } else {
                    j2 = tjcVar.R;
                    j3 = (tjcVar.T - tjcVar.S) + j2;
                }
                long j5 = j / 1000000;
                if (j5 < j2) {
                    f9 = q53.h.getInterpolation(Utilities.i(1.0f - (((float) (j2 - j5)) / 400.0f), 1.0f, 0.0f));
                } else if (j5 > j3) {
                    f9 = q53.h.getInterpolation(Utilities.i(1.0f - (((float) (j5 - j3)) / 400.0f), 1.0f, 0.0f));
                }
                if (f9 > 0.0f) {
                    if (this.isPhoto) {
                        k = Utilities.k(j5, tjcVar.U, 0L);
                    } else {
                        k = Utilities.k((j5 - tjcVar.R) + tjcVar.S, tjcVar.U, 0L);
                    }
                    while (!tjcVar.L) {
                        int[] iArr = tjcVar.K.d;
                        f = 2.0f;
                        if (iArr[3] >= Math.min(k, iArr[4])) {
                            break;
                        }
                        km kmVar = tjcVar.K;
                        int i6 = kmVar.d[3];
                        kmVar.r(false);
                        int i7 = tjcVar.K.d[3];
                        if (i7 <= i6 && (i7 != 0 || i6 != 0)) {
                            tjcVar.L = true;
                            break;
                        }
                    }
                }
                f = 2.0f;
            } else {
                f = 2.0f;
                float f10 = f8 + tjcVar.F;
                tjcVar.E = f10;
                for (int i8 = (int) f10; i5 != i8; i8--) {
                    tjcVar.K.r(true);
                }
            }
            hm hmVar = tjcVar.K.w;
            if (hmVar != null) {
                bitmap = hmVar.b;
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                if (tjcVar.a == 5) {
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
                        if ((tjcVar.b & 8) != 0) {
                            i2 = i;
                        } else {
                            i2 = 0;
                        }
                        applyRoundRadius(tjcVar, bitmap8, i2);
                    }
                    bitmap2 = this.stickerBitmap;
                }
                if (bitmap2 != null) {
                    GLES20.glBindTexture(3553, this.stickerTexture[0]);
                    GLUtils.texImage2D(3553, 0, bitmap2, 0);
                    int i9 = this.stickerTexture[0];
                    float f11 = tjcVar.c;
                    float f12 = tjcVar.d;
                    float f13 = tjcVar.f;
                    float f14 = tjcVar.g;
                    float f15 = tjcVar.e;
                    if ((tjcVar.b & 2) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    drawTexture(false, i9, f11, f12, f13, f14, f15, z2);
                }
            }
        } else {
            if (tjcVar.G != null) {
                GLES20.glBindTexture(3553, this.stickerTexture[0]);
                GLUtils.texImage2D(3553, 0, tjcVar.G, 0);
                int i10 = this.stickerTexture[0];
                float f16 = tjcVar.c;
                float f17 = tjcVar.h;
                float f18 = f16 - (f17 / 2.0f);
                float f19 = tjcVar.d;
                float f20 = tjcVar.i;
                float f21 = f19 - (f20 / 2.0f);
                float f22 = tjcVar.f + f17;
                float f23 = f20 + tjcVar.g;
                float f24 = tjcVar.e;
                if (tjcVar.a == 2 && (tjcVar.b & 2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                drawTexture(false, i10, f18, f21, f22, f23, f24, z);
            }
            ArrayList arrayList = tjcVar.k;
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i11 = 0; i11 < tjcVar.k.size(); i11++) {
                    sjc sjcVar = (sjc) tjcVar.k.get(i11);
                    if (sjcVar != null && (tjcVar2 = sjcVar.b) != null) {
                        drawEntity(tjcVar2, tjcVar.l, j);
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
                this.bitmapData[i7] = (((float) zo8.d(d2, d3, d * Math.sin(d2))) * f14) + f15;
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

    private void initCollagePart(int i, ujc ujcVar) {
        float f;
        dm2 dm2Var;
        MediaCodecPlayer mediaCodecPlayer;
        AtomicInteger atomicInteger = new AtomicInteger(ujcVar.l);
        AtomicInteger atomicInteger2 = new AtomicInteger(ujcVar.m);
        AtomicInteger atomicInteger3 = new AtomicInteger(0);
        boolean z = ujcVar.b;
        int[] iArr = this.collageTextures;
        if (z) {
            GLES20.glBindTexture(36197, iArr[i]);
            GLES20.glTexParameteri(36197, 10241, 9728);
            GLES20.glTexParameteri(36197, 10240, 9728);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.collageTextures[i]);
            ujcVar.z = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(ujcVar.l, ujcVar.m);
            try {
                mediaCodecPlayer = new MediaCodecPlayer(ujcVar.d, new Surface(ujcVar.z));
                ujcVar.B = mediaCodecPlayer;
            } catch (Exception e) {
                zd4.g(e, true);
                ujcVar.B = null;
                mediaCodecPlayer = null;
            }
            if (mediaCodecPlayer != null) {
                atomicInteger.set(mediaCodecPlayer.getOrientedWidth());
                atomicInteger2.set(ujcVar.B.getOrientedHeight());
                atomicInteger3.set(ujcVar.B.getOrientation());
            } else {
                ujcVar.z.release();
                ujcVar.z = null;
                GLES20.glDeleteTextures(1, this.collageTextures, i);
                GLES20.glGenTextures(1, this.collageTextures, i);
                GLES20.glBindTexture(3553, this.collageTextures[i]);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                km kmVar = new km(new File(ujcVar.d), true, 0L, 0, null, null, null, 0L, dgc.t0, true, 512, 512, null, 0, true);
                ujcVar.u = kmVar;
                if (kmVar.y && kmVar.f0) {
                    kk4.i("Failed to decode with ffmpeg software codecs");
                    return;
                }
                ujcVar.v = 1000.0f / kmVar.d[5];
                Bitmap r = kmVar.r(false);
                if (r != null) {
                    GLUtils.texImage2D(3553, 0, r, 0);
                }
                atomicInteger.set(ujcVar.u.getIntrinsicWidth());
                atomicInteger2.set(ujcVar.u.getIntrinsicHeight());
                atomicInteger3.set(ujcVar.u.d[2]);
            }
        } else {
            GLES20.glBindTexture(3553, iArr[i]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inMutable = true;
            Bitmap decodeFile = BitmapFactory.decodeFile(ujcVar.d, options);
            Pair O0 = gl.O0(ujcVar.d);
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
        float a = ujcVar.r.a(2.0f) - 1.0f;
        cm2 cm2Var = ujcVar.r;
        cm2 cm2Var2 = ujcVar.r;
        cm2 cm2Var3 = ujcVar.r;
        cm2 cm2Var4 = ujcVar.r;
        int i2 = cm2Var4.a.c;
        int i3 = cm2Var4.c;
        float[] fArr = {a, -(((2.0f / cm2Var.a.c) * cm2Var.c) - 1.0f), cm2Var.b(2.0f) - 1.0f, -(((2.0f / cm2Var2.a.c) * cm2Var2.c) - 1.0f), cm2Var2.a(2.0f) - 1.0f, -(((2.0f / cm2Var3.a.c) * (cm2Var3.c + 1)) - 1.0f), cm2Var3.b(2.0f) - 1.0f, -(((2.0f / i2) * (i3 + 1)) - 1.0f)};
        float f3 = this.transformedWidth / dm2Var.d[i3];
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
        ujcVar.s = floats(fArr);
        ujcVar.t = floats(fArr2);
    }

    private void initLinkEntity(tjc tjcVar) {
        l96 l96Var = new l96(org.telegram.messenger.a.b, tjcVar.Q);
        l96Var.V = true;
        l96Var.b(dgc.t0, tjcVar.a0, false);
        boolean e = l96Var.e();
        byte b = tjcVar.b;
        if (e) {
            l96Var.setPreviewType(b);
        } else {
            l96Var.c(b, tjcVar.l);
        }
        int i = tjcVar.q;
        int i2 = l96Var.f;
        l96Var.setMaxWidth(i + i2 + i2);
        l96Var.measure(View.MeasureSpec.makeMeasureSpec(tjcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(tjcVar.r, 1073741824));
        l96Var.layout(0, 0, tjcVar.q, tjcVar.r);
        float f = tjcVar.f * this.transformedWidth;
        int i3 = tjcVar.q;
        float f2 = f / i3;
        tjcVar.G = Bitmap.createBitmap(((int) (i3 * f2)) + 16, ((int) (tjcVar.r * f2)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(tjcVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f2, f2);
        l96Var.draw(canvas);
        float f3 = 16.0f * f2;
        tjcVar.h = f3 / this.transformedWidth;
        tjcVar.i = f3 / this.transformedHeight;
    }

    private void initLocationEntity(tjc tjcVar) {
        float f;
        float f2;
        byte b = tjcVar.a;
        rg6 rg6Var = new rg6(org.telegram.messenger.a.b, tjcVar.Q);
        rg6Var.setIsVideo(true);
        rg6Var.setText(tjcVar.j);
        rg6Var.e(tjcVar.b, tjcVar.l);
        if (tjcVar.P != null && tjcVar.k.isEmpty()) {
            rg6Var.d(dgc.t0, tjcVar.P.c);
        }
        rg6Var.setMaxWidth(tjcVar.q);
        if (tjcVar.k.size() == 1) {
            rg6Var.y = true;
            rg6Var.c = true;
            rg6Var.requestLayout();
        }
        rg6Var.measure(View.MeasureSpec.makeMeasureSpec(tjcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(tjcVar.r, 1073741824));
        rg6Var.layout(0, 0, tjcVar.q, tjcVar.r);
        float f3 = tjcVar.f * this.transformedWidth;
        float f4 = tjcVar.q;
        float f5 = f3 / f4;
        tjcVar.G = Bitmap.createBitmap(((int) (f4 * f5)) + 16, ((int) (tjcVar.r * f5)) + 16, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(tjcVar.G);
        canvas.translate(8.0f, 8.0f);
        canvas.scale(f5, f5);
        rg6Var.draw(canvas);
        float f6 = 16.0f * f5;
        tjcVar.h = f6 / this.transformedWidth;
        tjcVar.i = f6 / this.transformedHeight;
        if (tjcVar.k.size() == 1) {
            sjc sjcVar = (sjc) tjcVar.k.get(0);
            tjc tjcVar2 = new tjc();
            sjcVar.b = tjcVar2;
            tjcVar2.j = sjcVar.a;
            tjcVar2.b = sjcVar.c;
            RectF rectF = new RectF();
            float f7 = rg6Var.J;
            float f8 = rg6Var.d.left + 2.25f;
            float f9 = rg6Var.E;
            float f10 = rg6Var.K;
            float f11 = rg6Var.O;
            float f12 = f9 * 21.33f;
            rectF.set((f8 * f9) + f7, pp1.z(f11, f12, 2.0f, f10), nm9.u(f8, 21.33f, f9, f7), nf4.e(f12, f11, 2.0f, f10));
            float centerX = ((rectF.centerX() / tjcVar.q) * tjcVar.f) + tjcVar.c;
            float f13 = tjcVar.d;
            float centerY = rectF.centerY() / tjcVar.r;
            float f14 = tjcVar.g;
            float f15 = (centerY * f14) + f13;
            if (tjcVar.e != 0.0f) {
                float f16 = (tjcVar.f / 2.0f) + tjcVar.c;
                float f17 = (f14 / 2.0f) + tjcVar.d;
                float f18 = this.transformedWidth / this.transformedHeight;
                double d = centerX - f16;
                double d2 = (f15 - f17) / f18;
                f2 = 2.0f;
                float cos = ((float) ((Math.cos(-f) * d) - (Math.sin(-tjcVar.e) * d2))) + f16;
                f15 = (((float) zo8.d(-tjcVar.e, d2, Math.sin(-tjcVar.e) * d)) * f18) + f17;
                centerX = cos;
            } else {
                f2 = 2.0f;
            }
            sjcVar.b.f = (rectF.width() / tjcVar.q) * tjcVar.f;
            sjcVar.b.g = (rectF.height() / tjcVar.r) * tjcVar.g;
            tjc tjcVar3 = sjcVar.b;
            float f19 = tjcVar3.f * 1.2f;
            tjcVar3.f = f19;
            float f20 = tjcVar3.g * 1.2f;
            tjcVar3.g = f20;
            tjcVar3.c = centerX - (f19 / f2);
            tjcVar3.d = f15 - (f20 / f2);
            tjcVar3.e = tjcVar.e;
            initStickerEntity(tjcVar3);
        }
    }

    public void initStickerEntity(tjc tjcVar) {
        jr6 jr6Var;
        jr6 jr6Var2;
        int i = (int) (tjcVar.f * this.transformedWidth);
        tjcVar.Y = i;
        int i2 = (int) (tjcVar.g * this.transformedHeight);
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
        float f = 0.0f;
        if ((b & 1) != 0) {
            if (i > 0 && i3 > 0) {
                tjcVar.G = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                RLottieNative a = RLottieNative.a(tjcVar.j, null, null, null, 0, null);
                tjcVar.D = a;
                if (a != null) {
                    f = a.a[1] / this.videoFps;
                }
                tjcVar.F = f;
            }
        } else if ((b & 4) != 0) {
            tjcVar.L = false;
            km kmVar = new km(new File(tjcVar.j), true, 0L, 0, null, null, null, 0L, dgc.t0, true, 512, 512, null, 0, true);
            tjcVar.K = kmVar;
            tjcVar.F = kmVar.d[5] / this.videoFps;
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
            if (decodeFile != null && (jr6Var = tjcVar.u) != null) {
                decodeFile = Bitmap.createBitmap((int) Math.max(1.0f, jr6Var.e * decodeFile.getWidth()), (int) Math.max(1.0f, tjcVar.u.f * tjcVar.G.getHeight()), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(decodeFile);
                canvas.translate(decodeFile.getWidth() / 2.0f, decodeFile.getHeight() / 2.0f);
                canvas.rotate(-tjcVar.u.z);
                int width = tjcVar.G.getWidth();
                int height = tjcVar.G.getHeight();
                jr6 jr6Var3 = tjcVar.u;
                if (((jr6Var3.z + jr6Var3.k) / 90) % 2 == 1) {
                    width = tjcVar.G.getHeight();
                    height = tjcVar.G.getWidth();
                }
                jr6 jr6Var4 = tjcVar.u;
                float f2 = jr6Var4.e;
                float f3 = jr6Var4.f;
                float f4 = width;
                float f5 = height;
                canvas.clipRect(((-width) * f2) / 2.0f, ((-height) * f3) / 2.0f, (f2 * f4) / 2.0f, (f3 * f5) / 2.0f);
                float f6 = tjcVar.u.c;
                canvas.scale(f6, f6);
                jr6 jr6Var5 = tjcVar.u;
                canvas.translate(jr6Var5.a * f4, jr6Var5.b * f5);
                canvas.rotate(tjcVar.u.d + jr6Var2.k);
                if (tjcVar.u.l) {
                    canvas.scale(-1.0f, 1.0f);
                }
                canvas.rotate(tjcVar.u.z);
                canvas.translate((-tjcVar.G.getWidth()) / 2.0f, (-tjcVar.G.getHeight()) / 2.0f);
                canvas.drawBitmap(tjcVar.G, 0.0f, 0.0f, (Paint) null);
                tjcVar.G.recycle();
                tjcVar.G = decodeFile;
            }
            if (tjcVar.a == 2 && decodeFile != null) {
                tjcVar.s = gl.M(12.0f) / Math.min(tjcVar.q, tjcVar.r);
                Pair O0 = gl.O0(tjcVar.j);
                tjcVar.e = (float) (tjcVar.e - Math.toRadians(((Integer) O0.first).intValue()));
                if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
                    float f7 = tjcVar.c;
                    float f8 = tjcVar.f;
                    float f9 = (f8 / 2.0f) + f7;
                    float f10 = tjcVar.d;
                    float f11 = tjcVar.g;
                    float f12 = (f11 / 2.0f) + f10;
                    float f13 = this.transformedWidth;
                    float f14 = this.transformedHeight;
                    float f15 = (f8 * f13) / f14;
                    float f16 = (f11 * f14) / f13;
                    tjcVar.f = f16;
                    tjcVar.g = f15;
                    tjcVar.c = f9 - (f16 / 2.0f);
                    tjcVar.d = f12 - (f15 / 2.0f);
                }
                applyRoundRadius(tjcVar, tjcVar.G, 0);
            } else if (decodeFile != null) {
                float width2 = decodeFile.getWidth() / tjcVar.G.getHeight();
                if (width2 > 1.0f) {
                    float f17 = tjcVar.g;
                    float f18 = f17 / width2;
                    tjcVar.d = pp1.z(f17, f18, 2.0f, tjcVar.d);
                    tjcVar.g = f18;
                } else if (width2 < 1.0f) {
                    float f19 = tjcVar.f;
                    float f20 = width2 * f19;
                    tjcVar.c = pp1.z(f19, f20, 2.0f, tjcVar.c);
                    tjcVar.f = f20;
                }
            }
        }
    }

    private void initTextEntity(final tjc tjcVar) {
        int i;
        int i2;
        int i3;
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
                            float f6 = TextureRenderer.this.transformedWidth / TextureRenderer.this.transformedHeight;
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
                            TextureRenderer.this.initStickerEntity(tjcVar5);
                        }
                    }
                };
                int i6 = sjcVar.offset;
                spannableString.setSpan(gmVar, i6, sjcVar.length + i6, 33);
            }
            i4 = i5;
        }
        uv3Var.setText(yw3.m(spannableString, uv3Var.getPaint().getFontMetricsInt(), false, null, 0));
        uv3Var.setTextColor(tjcVar.l);
        Editable text = uv3Var.getText();
        if (text != null) {
            for (vw3 vw3Var : (vw3[]) text.getSpans(0, text.length(), vw3.class)) {
                vw3Var.b = 0.85f;
            }
        }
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
        if (tjcVar.a == 11) {
            uv3Var.setMaxLines(3);
            yc1.v(uv3Var, tjcVar.b);
        }
        uv3Var.measure(View.MeasureSpec.makeMeasureSpec(tjcVar.q, 1073741824), View.MeasureSpec.makeMeasureSpec(tjcVar.r, 1073741824));
        uv3Var.layout(0, 0, tjcVar.q, tjcVar.r);
        tjcVar.G = Bitmap.createBitmap(tjcVar.q, tjcVar.r, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(tjcVar.G);
        if (tjcVar.a == 11 && tjcVar.X != null) {
            uv3Var.setTallFrame(true);
            uv3Var.setSpokenWords(tjcVar.X);
            uv3Var.A(tjcVar.V);
            tjcVar.I = uv3Var;
            tjcVar.J = canvas;
        }
        uv3Var.draw(canvas);
    }

    private boolean isCollage() {
        if (this.collageParts != null) {
            return true;
        }
        return false;
    }

    private void stepCollagePart(int i, ujc ujcVar, long j) {
        boolean z;
        km kmVar;
        float f;
        Bitmap r;
        long j2;
        long j3 = (j / 1000000) - ujcVar.f;
        float f2 = ujcVar.k;
        long j4 = ujcVar.o;
        long k = Utilities.k(j3, f2 * ((float) j4), ujcVar.j * ((float) j4));
        MediaCodecPlayer mediaCodecPlayer = ujcVar.B;
        if (mediaCodecPlayer != null) {
            mediaCodecPlayer.ensure(k);
            ujcVar.z.updateTexImage();
            return;
        }
        km kmVar2 = ujcVar.u;
        if (kmVar2 != null) {
            int i2 = kmVar2.d[3];
            if (i2 <= 0) {
                z = true;
            } else {
                z = false;
            }
            if ((k < i2 || (z && k > 1000)) && kmVar2.e0 != null) {
                kmVar2.e0.g(k, true);
            }
            do {
                kmVar = ujcVar.u;
                int i3 = kmVar.d[3];
                f = (float) k;
                if ((ujcVar.v * 2.0f) + i3 >= f) {
                    break;
                }
                j2 = i3;
                if (kmVar.e0 != null) {
                    kmVar.e0.c(null, false, kmVar.h0, kmVar.i0, false);
                }
                kmVar = ujcVar.u;
            } while (kmVar.d[3] != j2);
            if ((z || f > kmVar.d[3] - (ujcVar.v / 2.0f)) && (r = kmVar.r(false)) != null) {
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
            if (r11.a && this.firstFrame) {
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
                zd4.b("stMatrix = " + ((Object) sb));
                this.firstFrame = false;
            } else {
                i = 33985;
            }
            if (this.blendEnabled) {
                GLES20.glDisable(3042);
                this.blendEnabled = false;
            }
            uh4 uh4Var = this.filterShaders;
            if (uh4Var != null) {
                uh4Var.P0 = this.mSTMatrix;
                uh4Var.W0 = false;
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
                uh4 uh4Var2 = this.filterShaders;
                if (uh4Var2 != null) {
                    i8 = uh4Var2.g(i6 ^ 1);
                    uh4 uh4Var3 = this.filterShaders;
                    int i18 = uh4Var3.X0;
                    i10 = uh4Var3.Y0;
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
        ArrayList<tjc> arrayList = this.mediaEntities;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                tjc tjcVar = this.mediaEntities.get(i);
                RLottieNative rLottieNative = tjcVar.D;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                km kmVar = tjcVar.K;
                if (kmVar != null) {
                    kmVar.u();
                }
                View view = tjcVar.I;
                if (view instanceof jv3) {
                    jv3 jv3Var = (jv3) view;
                    gm.release(jv3Var, jv3Var.F);
                }
                Bitmap bitmap = tjcVar.G;
                if (bitmap != null) {
                    bitmap.recycle();
                    tjcVar.G = null;
                }
            }
        }
        ArrayList<ujc> arrayList2 = this.collageParts;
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

    public void setBreakStrategy(uv3 uv3Var) {
        uv3Var.setBreakStrategy(0);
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
