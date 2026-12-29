package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.os.SystemClock;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public class MediaCodecVideoConvertor {
    private static final int MAX_DECODER_INPUTS_PER_LOOP = 8;
    private static final int MEDIACODEC_TIMEOUT_DEFAULT = 2500;
    private static final int MEDIACODEC_TIMEOUT_INCREASED = 22000;
    private static final int PROCESSOR_TYPE_INTEL = 2;
    private static final int PROCESSOR_TYPE_MTK = 3;
    private static final int PROCESSOR_TYPE_OTHER = 0;
    private static final int PROCESSOR_TYPE_QCOM = 1;
    private static final int PROCESSOR_TYPE_SEC = 4;
    private static final int PROCESSOR_TYPE_TI = 5;
    private iw6 callback;
    private long endPresentationTime;
    private MediaExtractor extractor;
    private boolean forceAvc;
    private boolean legacyCodecSetup;
    private Muxer muxer;
    private String outputMimeType;

    public class ConversionCanceledException extends RuntimeException {
        public ConversionCanceledException() {
            super("canceled conversion");
        }
    }

    public static class ConvertVideoParams {
        int account;
        long avatarStartTime;
        String backgroundPath;
        int bitrate;
        String blurPath;
        File cacheFile;
        iw6 callback;
        vm2 collage;
        ArrayList<xdf> collageParts;
        tv6 cropState;
        long duration;
        long endTime;
        int framerate;
        Integer gradientBottomColor;
        Integer gradientTopColor;
        eib hdrInfo;
        boolean isDark;
        boolean isPhoto;
        boolean isRound;
        boolean isSecret;
        boolean isSticker;
        boolean isStory;
        ArrayList<wdf> mediaEntities;
        String messagePath;
        String messageVideoMaskPath;
        boolean muted;
        boolean needCompress;
        int originalBitrate;
        int originalHeight;
        int originalWidth;
        String paintPath;
        int resultHeight;
        int resultWidth;
        int rotationValue;
        dw6 savedFilterState;
        public ArrayList<MixedSoundInfo> soundInfos = new ArrayList<>();
        long startTime;
        long videoOffset;
        String videoPath;
        float volume;
        long wallpaperPeerId;

        private ConvertVideoParams() {
        }

        public static ConvertVideoParams of(String str, File file, long j, int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, long j3, long j4, boolean z2, long j5, iw6 iw6Var, ydf ydfVar) {
            ConvertVideoParams convertVideoParams = new ConvertVideoParams();
            convertVideoParams.videoPath = str;
            convertVideoParams.videoOffset = j;
            convertVideoParams.cacheFile = file;
            convertVideoParams.rotationValue = i;
            convertVideoParams.isSecret = z;
            convertVideoParams.originalWidth = i2;
            convertVideoParams.originalHeight = i3;
            convertVideoParams.resultWidth = i4;
            convertVideoParams.resultHeight = i5;
            convertVideoParams.framerate = i6;
            convertVideoParams.bitrate = i7;
            convertVideoParams.originalBitrate = i8;
            convertVideoParams.startTime = j2;
            convertVideoParams.endTime = j3;
            convertVideoParams.avatarStartTime = j4;
            convertVideoParams.needCompress = z2;
            convertVideoParams.duration = j5;
            convertVideoParams.savedFilterState = ydfVar.B;
            convertVideoParams.paintPath = ydfVar.C;
            convertVideoParams.blurPath = ydfVar.D;
            convertVideoParams.mediaEntities = ydfVar.H;
            convertVideoParams.isPhoto = ydfVar.J;
            convertVideoParams.cropState = ydfVar.I;
            convertVideoParams.isRound = ydfVar.s;
            convertVideoParams.callback = iw6Var;
            convertVideoParams.gradientTopColor = ydfVar.Q;
            convertVideoParams.gradientBottomColor = ydfVar.R;
            convertVideoParams.muted = ydfVar.u;
            convertVideoParams.volume = ydfVar.v;
            convertVideoParams.isStory = ydfVar.K;
            convertVideoParams.hdrInfo = ydfVar.L;
            convertVideoParams.isDark = ydfVar.T;
            convertVideoParams.wallpaperPeerId = ydfVar.U;
            convertVideoParams.account = ydfVar.S;
            convertVideoParams.messagePath = ydfVar.E;
            convertVideoParams.messageVideoMaskPath = ydfVar.F;
            convertVideoParams.backgroundPath = ydfVar.G;
            convertVideoParams.isSticker = ydfVar.O;
            convertVideoParams.collage = ydfVar.M;
            convertVideoParams.collageParts = ydfVar.N;
            return convertVideoParams;
        }
    }

    public class DecoderFeeder extends Thread {
        private ByteBuffer audioBuffer;
        private final int audioIndex;
        private final int audioTrackIndex;
        private final MediaCodec decoder;
        private final float durationS;
        private final long endTime;
        volatile Throwable error;
        private final MediaExtractor extractor;
        private int maxBufferSize;
        private final Muxer muxer;
        private final long startTime;
        volatile boolean stopFeeding;
        private final int videoIndex;

        public DecoderFeeder(MediaExtractor mediaExtractor, MediaCodec mediaCodec, int i, int i2, Muxer muxer, int i3, long j, long j2, float f, ByteBuffer byteBuffer, int i4) {
            super("DecoderFeeder");
            this.extractor = mediaExtractor;
            this.decoder = mediaCodec;
            this.videoIndex = i;
            this.audioIndex = i2;
            this.muxer = muxer;
            this.audioTrackIndex = i3;
            this.startTime = j;
            this.endTime = j2;
            this.durationS = f;
            this.audioBuffer = byteBuffer;
            this.maxBufferSize = i4;
        }

        public void finish() {
            this.stopFeeding = true;
            boolean z = false;
            while (isAlive()) {
                try {
                    join();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }

        @Override
        public void run() {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            while (!this.stopFeeding) {
                try {
                    if (MediaCodecVideoConvertor.this.callback == null || !((ydf) ((c90) MediaCodecVideoConvertor.this.callback).b).W) {
                        int sampleTrackIndex = this.extractor.getSampleTrackIndex();
                        if (sampleTrackIndex == this.videoIndex) {
                            int dequeueInputBuffer = this.decoder.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = this.extractor.readSampleData(this.decoder.getInputBuffer(dequeueInputBuffer), 0);
                                MediaCodec mediaCodec = this.decoder;
                                if (readSampleData < 0) {
                                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                    return;
                                } else {
                                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, this.extractor.getSampleTime(), 0);
                                    this.extractor.advance();
                                }
                            } else {
                                continue;
                            }
                        } else {
                            int i = this.audioIndex;
                            if (i != -1 && sampleTrackIndex == i) {
                                if (Build.VERSION.SDK_INT >= 28) {
                                    long sampleSize = this.extractor.getSampleSize();
                                    if (sampleSize > this.maxBufferSize) {
                                        int i2 = (int) (sampleSize + 1024);
                                        this.maxBufferSize = i2;
                                        this.audioBuffer = ByteBuffer.allocateDirect(i2);
                                    }
                                }
                                int readSampleData2 = this.extractor.readSampleData(this.audioBuffer, 0);
                                bufferInfo.size = readSampleData2;
                                if (readSampleData2 >= 0) {
                                    bufferInfo.presentationTimeUs = this.extractor.getSampleTime();
                                    this.extractor.advance();
                                    if (bufferInfo.size > 0) {
                                        long j = this.endTime;
                                        if (j < 0 || bufferInfo.presentationTimeUs < j) {
                                            bufferInfo.offset = 0;
                                            bufferInfo.flags = this.extractor.getSampleFlags();
                                            this.muxer.writeSampleAndReport(this.audioTrackIndex, this.audioBuffer, bufferInfo, false, bufferInfo.presentationTimeUs - this.startTime, MediaCodecVideoConvertor.this.callback, this.durationS);
                                        }
                                    }
                                } else {
                                    return;
                                }
                            } else if (sampleTrackIndex == -1) {
                                while (!this.stopFeeding) {
                                    int dequeueInputBuffer2 = this.decoder.dequeueInputBuffer(2500L);
                                    if (dequeueInputBuffer2 >= 0) {
                                        this.decoder.queueInputBuffer(dequeueInputBuffer2, 0, 0, 0L, 4);
                                        return;
                                    }
                                }
                                return;
                            } else {
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    this.error = th;
                    return;
                }
            }
        }
    }

    public final class EncoderDrainer extends Thread {
        private static final long DRAIN_TIMEOUT_US = 10000;
        private volatile Throwable error;
        private final EncoderOutput output;
        private volatile boolean stopped;

        public EncoderDrainer(EncoderOutput encoderOutput) {
            super("EncoderDrainer");
            this.output = encoderOutput;
        }

        public void finish() {
            this.stopped = true;
            boolean z = false;
            while (isAlive()) {
                try {
                    join();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }

        public void rethrowError() {
            Throwable th = this.error;
            if (th == null) {
                return;
            }
            if (!(th instanceof RuntimeException)) {
                cze.i(th);
                return;
            }
            throw ((RuntimeException) th);
        }

        @Override
        public void run() {
            while (!this.stopped && !this.output.isDone()) {
                try {
                    this.output.drain(10000L);
                } catch (Throwable th) {
                    if (this.error == null) {
                        this.error = th;
                    }
                    this.output.discardFromNowOn();
                    if (th instanceof IllegalStateException) {
                        SystemClock.sleep(10L);
                    }
                }
            }
        }
    }

    public final class EncoderOutput {
        private boolean discard;
        private volatile boolean done;
        private final float durationS;
        private final MediaCodec encoder;
        private final int height;
        private final Muxer muxer;
        private int prependHeaderSize;
        private final long startTime;
        private final int width;
        private final MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
        private int trackIndex = -5;
        private boolean firstEncode = true;

        public EncoderOutput(MediaCodec mediaCodec, Muxer muxer, int i, int i2, long j, float f) {
            this.encoder = mediaCodec;
            this.muxer = muxer;
            this.width = i;
            this.height = i2;
            this.startTime = j;
            this.durationS = f;
        }

        public void discardFromNowOn() {
            this.discard = true;
        }

        public boolean drain(long j) {
            boolean z;
            ByteBuffer byteBuffer;
            ByteBuffer byteBuffer2;
            int limit;
            int dequeueOutputBuffer = this.encoder.dequeueOutputBuffer(this.info, j);
            int i = 0;
            if (dequeueOutputBuffer == -1) {
                return false;
            }
            if (dequeueOutputBuffer == -3) {
                return true;
            }
            if (dequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.encoder.getOutputFormat();
                if (this.trackIndex == -5 && outputFormat != null) {
                    this.trackIndex = this.muxer.addTrack(outputFormat, false);
                    if (outputFormat.containsKey("prepend-sps-pps-to-idr-frames") && outputFormat.getInteger("prepend-sps-pps-to-idr-frames") == 1) {
                        ByteBuffer byteBuffer3 = outputFormat.getByteBuffer("csd-0");
                        ByteBuffer byteBuffer4 = outputFormat.getByteBuffer("csd-1");
                        if (byteBuffer3 == null) {
                            limit = 0;
                        } else {
                            limit = byteBuffer3.limit();
                        }
                        if (byteBuffer4 != null) {
                            i = byteBuffer4.limit();
                        }
                        this.prependHeaderSize = limit + i;
                    }
                }
                return true;
            } else if (dequeueOutputBuffer >= 0) {
                ByteBuffer outputBuffer = this.encoder.getOutputBuffer(dequeueOutputBuffer);
                if (outputBuffer != null) {
                    MediaCodec.BufferInfo bufferInfo = this.info;
                    int i2 = bufferInfo.size;
                    if (i2 > 1 && !this.discard) {
                        int i3 = bufferInfo.flags;
                        if ((i3 & 2) == 0) {
                            int i4 = this.prependHeaderSize;
                            if (i4 != 0 && (i3 & 1) != 0) {
                                bufferInfo.offset += i4;
                                bufferInfo.size = i2 - i4;
                            }
                            if (this.firstEncode && (i3 & 1) != 0) {
                                MediaCodecVideoConvertor.cutOfNalData(MediaCodecVideoConvertor.this.outputMimeType, outputBuffer, this.info);
                                this.firstEncode = false;
                            }
                            Muxer muxer = this.muxer;
                            int i5 = this.trackIndex;
                            MediaCodec.BufferInfo bufferInfo2 = this.info;
                            muxer.writeSampleAndReport(i5, outputBuffer, bufferInfo2, true, bufferInfo2.presentationTimeUs - this.startTime, MediaCodecVideoConvertor.this.callback, this.durationS);
                        } else if (this.trackIndex == -5) {
                            byte[] bArr = new byte[i2];
                            outputBuffer.limit(bufferInfo.offset + i2);
                            outputBuffer.position(this.info.offset);
                            outputBuffer.get(bArr);
                            for (int i6 = this.info.size - 1; i6 >= 0 && i6 > 3; i6--) {
                                if (bArr[i6] == 1 && bArr[i6 - 1] == 0 && bArr[i6 - 2] == 0) {
                                    int i7 = i6 - 3;
                                    if (bArr[i7] == 0) {
                                        byteBuffer = ByteBuffer.allocate(i7);
                                        byteBuffer2 = ByteBuffer.allocate(this.info.size - i7);
                                        byteBuffer.put(bArr, 0, i7).position(0);
                                        byteBuffer2.put(bArr, i7, this.info.size - i7).position(0);
                                        break;
                                    }
                                }
                            }
                            byteBuffer = null;
                            byteBuffer2 = null;
                            MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MediaCodecVideoConvertor.this.outputMimeType, this.width, this.height);
                            if (byteBuffer != null && byteBuffer2 != null) {
                                createVideoFormat.setByteBuffer("csd-0", byteBuffer);
                                createVideoFormat.setByteBuffer("csd-1", byteBuffer2);
                            }
                            this.trackIndex = this.muxer.addTrack(createVideoFormat, false);
                        }
                    }
                    if ((this.info.flags & 4) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.encoder.releaseOutputBuffer(dequeueOutputBuffer, false);
                    if (z) {
                        this.done = true;
                    }
                    return true;
                }
                gn4.h(sh4.p(dequeueOutputBuffer, "encoderOutputBuffer ", " was null"));
                return false;
            } else {
                gn4.h(mob.j(dequeueOutputBuffer, "unexpected result from encoder.dequeueOutputBuffer: "));
                return false;
            }
        }

        public int getTrackIndex() {
            return this.trackIndex;
        }

        public boolean isDone() {
            return this.done;
        }
    }

    public static class MixedSoundInfo {
        final String audioFile;
        public long audioOffset;
        public long duration;
        public long startTime;
        public float volume = 1.0f;

        public MixedSoundInfo(String str) {
            this.audioFile = str;
        }
    }

    private static boolean acceptsSize(MediaCodecInfo mediaCodecInfo, String str, int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        try {
            videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        } catch (Exception unused) {
        }
        if (videoCapabilities == null) {
            return true;
        }
        int i3 = ((i + 15) / 16) << 4;
        int i4 = ((i2 + 15) / 16) << 4;
        if (!videoCapabilities.isSizeSupported(i, i2) && !videoCapabilities.isSizeSupported(i2, i) && !videoCapabilities.isSizeSupported(i3, i4)) {
            if (!videoCapabilities.isSizeSupported(i4, i3)) {
                return false;
            }
        }
        return true;
    }

    private static void applyAudioInputs(ArrayList<MixedSoundInfo> arrayList, ArrayList<i20> arrayList2) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                MixedSoundInfo mixedSoundInfo = arrayList.get(i);
                try {
                    xz4 xz4Var = new xz4(mixedSoundInfo.audioFile);
                    AudioDecoder audioDecoder = xz4Var.b;
                    xz4Var.a = Math.max(0.0f, Math.min(mixedSoundInfo.volume, 1.0f));
                    long j = mixedSoundInfo.startTime;
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i2 > 0) {
                        if (i2 < 0) {
                            j = 0;
                        }
                        xz4Var.d = j;
                    }
                    long j2 = mixedSoundInfo.audioOffset;
                    if (j2 > 0) {
                        audioDecoder.setStartTimeUs(j2);
                    } else {
                        j2 = 0;
                    }
                    long j3 = mixedSoundInfo.duration;
                    if (j3 > 0) {
                        audioDecoder.setEndTimeUs(j2 + j3);
                    }
                    arrayList2.add(xz4Var);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    private void checkConversionCanceled() {
        iw6 iw6Var = this.callback;
        if (iw6Var != null && ((ydf) ((c90) iw6Var).b).W) {
            throw new ConversionCanceledException();
        }
    }

    private boolean convertVideoInternal(org.telegram.messenger.video.MediaCodecVideoConvertor.ConvertVideoParams r138, boolean r139, int r140) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.MediaCodecVideoConvertor.convertVideoInternal(org.telegram.messenger.video.MediaCodecVideoConvertor$ConvertVideoParams, boolean, int):boolean");
    }

    private MediaCodec createEncoderForMimeType() {
        MediaCodec createEncoderByType;
        if (this.outputMimeType.equals("video/hevc") && Build.VERSION.SDK_INT >= 29) {
            String l = apa.l();
            if (l != null) {
                createEncoderByType = MediaCodec.createByCodecName(l);
            } else {
                createEncoderByType = null;
            }
        } else {
            if (this.outputMimeType.equals("video/hevc")) {
                this.outputMimeType = "video/avc";
            }
            createEncoderByType = MediaCodec.createEncoderByType(this.outputMimeType);
        }
        if (createEncoderByType == null && this.outputMimeType.equals("video/hevc")) {
            this.outputMimeType = "video/avc";
            return MediaCodec.createEncoderByType("video/avc");
        }
        return createEncoderByType;
    }

    private static String createFragmentShader(int i, int i2, int i3, int i4, boolean z, int i5, boolean z2) {
        int i6;
        int i7;
        String str;
        if (z2) {
            i7 = i3;
            i6 = i4;
        } else {
            i6 = i3;
            i7 = i4;
        }
        float f = i;
        float f2 = f / i6;
        float f3 = i2;
        float f4 = f3 / i7;
        int i8 = 1;
        int max = Math.max(1, Math.round(f2));
        int max2 = Math.max(1, Math.round(f4));
        if (apa.o() <= 1) {
            max2 = 1;
        } else {
            i8 = max;
        }
        int min = Math.min(i5, i8);
        int min2 = Math.min(i5, max2);
        float f5 = f2 / min;
        float f6 = f4 / min2;
        float f7 = (-(min - 1)) / 2.0f;
        float f8 = (-(min2 - 1)) / 2.0f;
        if ((min & 1) == 0) {
            f7 += 0.01f;
        }
        if ((min2 & 1) == 0) {
            f8 += 0.01f;
        }
        StringBuilder p = eu2.p("source size ", i, "x", i2, "    dest size ");
        eu2.w(p, i3, "x", i4, "   rotated ");
        p.append(z2);
        p.append("   ratio ");
        p.append(f2);
        p.append("x");
        p.append(f4);
        p.append("   samples ");
        p.append(min);
        p.append("x");
        p.append(min2);
        p.append("   kernel scale ");
        p.append(f5);
        p.append("x");
        p.append(f6);
        ug4.b(p.toString());
        String glslFloat = glslFloat(f7);
        String glslFloat2 = glslFloat(f8);
        String glslFloat3 = glslFloat(f5);
        String glslFloat4 = glslFloat(f6);
        String glslFloat5 = glslFloat(min * min2);
        String glslFloat6 = glslFloat(1.0f / f);
        String glslFloat7 = glslFloat(1.0f / f3);
        if (z) {
            str = "#extension GL_OES_EGL_image_external : require\nuniform samplerExternalOES sTexture;\n";
        } else {
            str = "uniform sampler2D sTexture;\n";
        }
        StringBuilder n = mob.n(str, "precision highp float;\nvarying vec2 vTextureCoord;\nconst float offsetX = ", glslFloat, ";\nconst float offsetY = ", glslFloat2);
        zt6.x(n, ";\nconst float kernelScaleX = ", glslFloat3, ";\nconst float kernelScaleY = ", glslFloat4);
        zt6.x(n, ";\nconst float weightsum = ", glslFloat5, ";\nconst float pixelSizeX = ", glslFloat6);
        n.append(";\nconst float pixelSizeY = ");
        n.append(glslFloat7);
        n.append(";\nvoid main() {\n    vec3 accumulation = vec3(0.0);\n    for (int i = 0; i < ");
        n.append(min);
        n.append("; ++i) {\n        for (int j = 0; j < ");
        n.append(min2);
        n.append("; ++j) {\n            float x = (offsetX + float(i)) * kernelScaleX;\n            float y = (offsetY + float(j)) * kernelScaleY;\n            vec2 uv = vTextureCoord + vec2(\n                    x * pixelSizeX,\n                    y * pixelSizeY\n            );\n            accumulation += texture2D(sTexture, uv).rgb;\n        }\n    }\n    gl_FragColor = vec4(accumulation / weightsum, 1.0);\n}\n");
        return n.toString();
    }

    public static void cutOfNalData(String str, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        int i;
        if (str.equals("video/hevc")) {
            i = 3;
        } else {
            i = 1;
        }
        if (bufferInfo.size > 100) {
            byteBuffer.position(bufferInfo.offset);
            byte[] bArr = new byte[100];
            byteBuffer.get(bArr);
            int i2 = 0;
            for (int i3 = 0; i3 < 96; i3++) {
                if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 0 && bArr[i3 + 3] == 1 && (i2 = i2 + 1) > i) {
                    bufferInfo.offset += i3;
                    bufferInfo.size -= i3;
                    return;
                }
            }
        }
    }

    private MediaCodec getDecoderByFormat(MediaFormat mediaFormat) {
        MediaCodec mediaCodec = null;
        if (mediaFormat != null) {
            ArrayList arrayList = new ArrayList();
            String string = mediaFormat.getString("mime");
            arrayList.add(string);
            if ("video/dolby-vision".equals(string)) {
                arrayList.add("video/hevc");
                arrayList.add("video/avc");
            }
            Exception exc = null;
            while (!arrayList.isEmpty()) {
                try {
                    String str = (String) arrayList.remove(0);
                    mediaFormat.setString("mime", str);
                    return MediaCodec.createDecoderByType(str);
                } catch (Exception e) {
                    if (exc == null) {
                        exc = e;
                    }
                }
            }
            cze.i(exc);
            return mediaCodec;
        }
        gn4.h("getDecoderByFormat: format is null");
        return null;
    }

    private static String glslFloat(float f) {
        boolean z;
        if (f < 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = -f;
        }
        long round = Math.round(f * 1000000.0f);
        long j = round / 1000000;
        long j2 = round % 1000000;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        sb.append(j);
        sb.append('.');
        String valueOf = String.valueOf(j2);
        for (int length = valueOf.length(); length < 6; length++) {
            sb.append('0');
        }
        sb.append(valueOf);
        return sb.toString();
    }

    private static String hdrFragmentShader(int i, int i2, int i3, int i4, boolean z, eib eibVar, int i5, boolean z2) {
        int i6;
        int i7;
        String z22;
        if (!z) {
            return createFragmentShader(i, i2, i3, i4, false, i5, z2);
        }
        if (z2) {
            i7 = i3;
            i6 = i4;
        } else {
            i6 = i3;
            i7 = i4;
        }
        float f = i;
        float f2 = f / i6;
        float f3 = i2;
        float f4 = f3 / i7;
        int max = Math.max(1, Math.round(f2));
        int max2 = Math.max(1, Math.round(f4));
        if (apa.o() <= 1) {
            max = 1;
            max2 = 1;
        }
        int min = Math.min(i5, max);
        int min2 = Math.min(i5, max2);
        float f5 = f2 / min;
        float f6 = f4 / min2;
        float f7 = (-(min - 1)) / 2.0f;
        float f8 = (-(min2 - 1)) / 2.0f;
        if ((min & 1) == 0) {
            f7 += 0.01f;
        }
        if ((min2 & 1) == 0) {
            f8 += 0.01f;
        }
        StringBuilder p = eu2.p("HDR source size ", i, "x", i2, "    dest size ");
        eu2.w(p, i3, "x", i4, "   rotated ");
        p.append(z2);
        p.append("   ratio ");
        p.append(f2);
        p.append("x");
        p.append(f4);
        p.append("   samples ");
        p.append(min);
        p.append("x");
        p.append(min2);
        p.append("   kernel scale ");
        p.append(f5);
        p.append("x");
        p.append(f6);
        ug4.b(p.toString());
        String glslFloat = glslFloat(f7);
        String glslFloat2 = glslFloat(f8);
        String glslFloat3 = glslFloat(f5);
        String glslFloat4 = glslFloat(f6);
        String glslFloat5 = glslFloat(min * min2);
        String glslFloat6 = glslFloat(1.0f / f);
        String glslFloat7 = glslFloat(1.0f / f3);
        if (eibVar.a() == 1) {
            z22 = nm.z2(null, 2131624062);
        } else {
            z22 = nm.z2(null, 2131624063);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(z22);
        sb.append("\nvarying vec2 vTextureCoord;\nconst float offsetX = ");
        sb.append(glslFloat);
        sb.append(";\nconst float offsetY = ");
        sb.append(glslFloat2);
        zt6.x(sb, ";\nconst float kernelScaleX = ", glslFloat3, ";\nconst float kernelScaleY = ", glslFloat4);
        zt6.x(sb, ";\nconst float weightsum = ", glslFloat5, ";\nconst float pixelSizeX = ", glslFloat6);
        sb.append(";\nconst float pixelSizeY = ");
        sb.append(glslFloat7);
        sb.append(";\nvoid main() {\n    vec3 accumulation = vec3(0.0);\n    for (int i = 0; i < ");
        sb.append(min);
        sb.append("; ++i) {\n        for (int j = 0; j < ");
        sb.append(min2);
        sb.append("; ++j) {\n            float x = (offsetX + float(i)) * kernelScaleX;\n            float y = (offsetY + float(j)) * kernelScaleY;\n            vec2 uv = vTextureCoord + vec2(\n                    x * pixelSizeX,\n                    y * pixelSizeY\n            );\n            accumulation += TEX(uv).rgb;\n        }\n    }\n    gl_FragColor = vec4(accumulation / weightsum, 1.0);\n}\n");
        return sb.toString();
    }

    private boolean isMediatekAvcEncoder(MediaCodec mediaCodec) {
        return mediaCodec.getName().equals("c2.mtk.avc.encoder");
    }

    private static boolean isSocModel(String... strArr) {
        String str;
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        for (String str2 : strArr) {
            str = Build.SOC_MODEL;
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isSoftwareOnly(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        String lowerCase = mediaCodecInfo.getName().toLowerCase();
        if (!lowerCase.startsWith("omx.google.") && !lowerCase.startsWith("omx.ffmpeg.")) {
            if ((!lowerCase.startsWith("omx.sec.") || !lowerCase.contains(".sw.")) && !lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") && !lowerCase.startsWith("c2.android.") && !lowerCase.startsWith("c2.google.")) {
                if (lowerCase.startsWith("omx.") || lowerCase.startsWith("c2.")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    private static void limitBitrate(MediaCodec mediaCodec, String str, MediaFormat mediaFormat, int i) {
        try {
            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodec.getCodecInfo().getCapabilitiesForType(str).getVideoCapabilities();
            if (videoCapabilities != null) {
                i = Math.min(i, videoCapabilities.getBitrateRange().getUpper().intValue());
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        mediaFormat.setInteger("bitrate", i);
        if (mediaFormat.containsKey("max-bitrate")) {
            mediaFormat.setInteger("max-bitrate", i);
        }
    }

    private static ArrayList<String> otherCodecs(String str, boolean z, String str2, int i, int i2, boolean z2) {
        MediaCodecInfo[] codecInfos;
        String str3;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        try {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                if (mediaCodecInfo.isEncoder() == z && !mediaCodecInfo.getName().equals(str2) && !mediaCodecInfo.getName().endsWith(".secure") && (Build.VERSION.SDK_INT < 29 || !mediaCodecInfo.isAlias())) {
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            str3 = supportedTypes[i3];
                            if (str3.equalsIgnoreCase(str)) {
                                break;
                            }
                            i3++;
                        } else {
                            str3 = null;
                            break;
                        }
                    }
                    if (str3 != null) {
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str3);
                        if (!capabilitiesForType.isFeatureRequired("secure-playback") && !capabilitiesForType.isFeatureRequired("tunneled-playback") && acceptsSize(mediaCodecInfo, str3, i, i2)) {
                            if (isSoftwareOnly(mediaCodecInfo)) {
                                arrayList2.add(mediaCodecInfo.getName());
                            } else {
                                arrayList.add(mediaCodecInfo.getName());
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (!z2) {
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    private long readAndWriteTracks(android.media.MediaExtractor r28, org.telegram.messenger.video.MediaCodecVideoConvertor.Muxer r29, android.media.MediaCodec.BufferInfo r30, long r31, long r33, long r35, java.io.File r37, boolean r38) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.MediaCodecVideoConvertor.readAndWriteTracks(android.media.MediaExtractor, org.telegram.messenger.video.MediaCodecVideoConvertor$Muxer, android.media.MediaCodec$BufferInfo, long, long, long, java.io.File, boolean):long");
    }

    private static void rethrowWorkerError(DecoderFeeder decoderFeeder, EncoderDrainer encoderDrainer) {
        if (decoderFeeder != null && decoderFeeder.error != null) {
            boolean z = decoderFeeder.error instanceof RuntimeException;
            Throwable th = decoderFeeder.error;
            if (z) {
                throw ((RuntimeException) th);
            }
            throw new RuntimeException(th);
        } else if (encoderDrainer != null) {
            encoderDrainer.rethrowError();
        }
    }

    private static void setDecoderOperatingRate(MediaFormat mediaFormat) {
        int i = Build.VERSION.SDK_INT;
        if (i < 25) {
            return;
        }
        if (i >= 31 && isSocModel("s5e8835", "SA8155P")) {
            mediaFormat.setInteger("priority", 1);
        }
        mediaFormat.setInteger("operating-rate", 10000);
    }

    private static void setEncoderOperatingRate(MediaFormat mediaFormat) {
        int i = Build.VERSION.SDK_INT;
        if (i < 25) {
            return;
        }
        mediaFormat.setInteger("priority", 1);
        if (i == 26) {
            mediaFormat.setInteger("operating-rate", 30);
        } else if (i >= 31 && i <= 34 && isSocModel("SM8550", "SM7450", "SM6450", "SC9863A", "T612", "T606", "T603")) {
            mediaFormat.setInteger("operating-rate", 1000);
        } else {
            mediaFormat.setInteger("operating-rate", Integer.MAX_VALUE);
        }
    }

    public boolean convertVideo(ConvertVideoParams convertVideoParams) {
        if (convertVideoParams.isSticker) {
            return WebmEncoder.convert(convertVideoParams, 0);
        }
        this.callback = convertVideoParams.callback;
        return convertVideoInternal(convertVideoParams, false, 0);
    }

    public long getLastFrameTimestamp() {
        return this.endPresentationTime;
    }

    public static class Muxer {
        public final MediaMuxer mediaMuxer;
        public final MP4Builder mp4Builder;
        private long reportedPts;
        private boolean started;

        public Muxer(MP4Builder mP4Builder) {
            this.started = false;
            this.mp4Builder = mP4Builder;
            this.mediaMuxer = null;
        }

        public synchronized int addTrack(MediaFormat mediaFormat, boolean z) {
            MediaMuxer mediaMuxer = this.mediaMuxer;
            if (mediaMuxer != null) {
                return mediaMuxer.addTrack(mediaFormat);
            }
            MP4Builder mP4Builder = this.mp4Builder;
            if (mP4Builder != null) {
                return mP4Builder.addTrack(mediaFormat, z);
            }
            return 0;
        }

        public synchronized void finishMovie() {
            MediaMuxer mediaMuxer = this.mediaMuxer;
            if (mediaMuxer != null) {
                mediaMuxer.stop();
                this.mediaMuxer.release();
            } else {
                MP4Builder mP4Builder = this.mp4Builder;
                if (mP4Builder != null) {
                    mP4Builder.finishMovie();
                }
            }
        }

        public synchronized long getLastFrameTimestamp(int i, MediaCodec.BufferInfo bufferInfo) {
            if (this.mediaMuxer != null) {
                return bufferInfo.presentationTimeUs;
            }
            MP4Builder mP4Builder = this.mp4Builder;
            if (mP4Builder != null) {
                return mP4Builder.getLastFrameTimestamp(i);
            }
            return 0L;
        }

        public void start() {
            MediaMuxer mediaMuxer = this.mediaMuxer;
            if (mediaMuxer != null) {
                mediaMuxer.start();
            }
        }

        public synchronized void writeSampleAndReport(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z, long j, iw6 iw6Var, float f) {
            long writeSampleData = writeSampleData(i, byteBuffer, bufferInfo, z);
            long j2 = this.reportedPts;
            if (j > j2) {
                this.reportedPts = j;
            } else {
                j = j2;
            }
            if (writeSampleData != 0 && iw6Var != null) {
                ((c90) iw6Var).r(writeSampleData, (((float) j) / 1000.0f) / f);
            }
        }

        public synchronized long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
            MediaMuxer mediaMuxer = this.mediaMuxer;
            if (mediaMuxer != null) {
                if (!this.started) {
                    mediaMuxer.start();
                    this.started = true;
                }
                this.mediaMuxer.writeSampleData(i, byteBuffer, bufferInfo);
                return 0L;
            }
            MP4Builder mP4Builder = this.mp4Builder;
            if (mP4Builder == null) {
                return 0L;
            }
            return mP4Builder.writeSampleData(i, byteBuffer, bufferInfo, z);
        }

        public Muxer(MediaMuxer mediaMuxer) {
            this.started = false;
            this.mp4Builder = null;
            this.mediaMuxer = mediaMuxer;
        }
    }
}
