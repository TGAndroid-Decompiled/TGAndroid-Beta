package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public abstract class z5h {
    public static hf3 a(File file, q5a q5aVar, long j, long j2, boolean z, e6a e6aVar) {
        MediaFormat mediaFormat;
        long j3;
        long j4;
        String str;
        String str2;
        MediaFormat mediaFormat2;
        boolean z2;
        q5a q5aVar2 = q5aVar;
        long max = Math.max(0L, j * 1000);
        long max2 = Math.max(max, j2 * 1000);
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(file.getAbsolutePath());
            int d = d(mediaExtractor, true);
            int d2 = d(mediaExtractor, false);
            if (d >= 0 && (!z || d2 >= 0)) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(d);
                if (z) {
                    mediaFormat = mediaExtractor.getTrackFormat(d2);
                } else {
                    mediaFormat = null;
                }
                mediaExtractor.release();
                byte b = e6aVar.d;
                synchronized (q5aVar) {
                    q5aVar2.u = b;
                }
                if (mediaFormat != null) {
                    q5aVar2.o(mediaFormat, false);
                }
                mediaExtractor = new MediaExtractor();
                try {
                    mediaExtractor.setDataSource(file.getAbsolutePath());
                    int d3 = d(mediaExtractor, true);
                    long j5 = Long.MAX_VALUE;
                    if (d3 >= 0) {
                        mediaExtractor.selectTrack(d3);
                        j3 = Long.MIN_VALUE;
                        while (true) {
                            if (mediaExtractor.getSampleTime() < 0) {
                                break;
                            }
                            long sampleTime = mediaExtractor.getSampleTime();
                            if ((mediaExtractor.getSampleFlags() & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (sampleTime >= max2) {
                                break;
                            }
                            if (z2) {
                                if (sampleTime <= max) {
                                    j3 = sampleTime;
                                } else {
                                    j5 = sampleTime;
                                    break;
                                }
                            }
                            mediaExtractor.advance();
                        }
                    } else {
                        j3 = Long.MIN_VALUE;
                    }
                    mediaExtractor.release();
                    long[] jArr = {j3, j5};
                    long j6 = jArr[0];
                    long j7 = jArr[1];
                    if (j6 != Long.MIN_VALUE) {
                        if (j6 == max) {
                            q5aVar2.o(trackFormat, true);
                            b(file, q5aVar2, max, max, max2);
                            str2 = "copy";
                            j4 = 0;
                        } else {
                            long min = Math.min(j7, max2);
                            sh8 sh8Var = new sh8();
                            j4 = 0;
                            a6h.c(file, j6, max, min, e6aVar.a, e6aVar.b, e6aVar.c, e6aVar.d, sh8Var);
                            if (((MediaFormat) sh8Var.d) != null && !((ArrayList) sh8Var.b).isEmpty()) {
                                boolean n = q5a.n(trackFormat, (MediaFormat) sh8Var.d, "csd-0", "csd-1");
                                if (min >= max2) {
                                    if (n) {
                                        mediaFormat2 = trackFormat;
                                    } else {
                                        mediaFormat2 = (MediaFormat) sh8Var.d;
                                    }
                                    q5aVar2.o(mediaFormat2, true);
                                    e(q5aVar2, sh8Var, max);
                                    str2 = "reencode-range-in-gop";
                                    max = max;
                                } else {
                                    if (n) {
                                        q5aVar2.o(trackFormat, true);
                                        e(q5aVar2, sh8Var, max);
                                        b(file, q5aVar2, j7, max, max2);
                                        max = max;
                                        str = "reencode-head";
                                    } else {
                                        max = max;
                                        a6h.c(file, j6, max, max2, e6aVar.a, e6aVar.b, e6aVar.c, e6aVar.d, new gl2(q5aVar2, max, (byte) 7));
                                        str = "reencode-all";
                                    }
                                    str2 = str;
                                }
                            } else {
                                po6.o("Re-encoded trim start produced no frames");
                                return null;
                            }
                        }
                        if (z) {
                            mediaExtractor = new MediaExtractor();
                            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(2097152);
                            try {
                                mediaExtractor.setDataSource(file.getAbsolutePath());
                                int d4 = d(mediaExtractor, false);
                                if (d4 >= 0) {
                                    mediaExtractor.selectTrack(d4);
                                    mediaExtractor.seekTo(max, 2);
                                    while (mediaExtractor.getSampleTime() >= j4 && mediaExtractor.getSampleTime() < max) {
                                        mediaExtractor.advance();
                                    }
                                    while (mediaExtractor.getSampleTime() >= j4 && mediaExtractor.getSampleTime() < max2) {
                                        allocateDirect.clear();
                                        int readSampleData = mediaExtractor.readSampleData(allocateDirect, 0);
                                        if (readSampleData < 0) {
                                            break;
                                        }
                                        bufferInfo.set(0, readSampleData, mediaExtractor.getSampleTime(), mediaExtractor.getSampleFlags());
                                        q5aVar2.r(false, allocateDirect, bufferInfo, -max);
                                        mediaExtractor.advance();
                                        q5aVar2 = q5aVar;
                                    }
                                } else {
                                    throw new IOException("Source track disappeared");
                                }
                            } finally {
                            }
                        }
                        return new hf3(max / 1000, q5aVar.h(), str2);
                    }
                    po6.o("Trim range has no video sync sample");
                    return null;
                } finally {
                }
            }
            throw new IOException("Source file has no required tracks");
        } finally {
        }
    }

    public static void b(File file, q5a q5aVar, long j, long j2, long j3) {
        ByteBuffer byteBuffer;
        MediaCodec.BufferInfo bufferInfo;
        q5a q5aVar2;
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(2097152);
        try {
            mediaExtractor.setDataSource(file.getAbsolutePath());
            int d = d(mediaExtractor, true);
            if (d >= 0) {
                mediaExtractor.selectTrack(d);
                mediaExtractor.seekTo(j, 0);
                while (mediaExtractor.getSampleTime() >= 0) {
                    long sampleTime = mediaExtractor.getSampleTime();
                    if (sampleTime >= j3) {
                        break;
                    }
                    if (sampleTime >= j) {
                        allocateDirect.clear();
                        int readSampleData = mediaExtractor.readSampleData(allocateDirect, 0);
                        if (readSampleData < 0) {
                            break;
                        }
                        bufferInfo2.set(0, readSampleData, sampleTime, mediaExtractor.getSampleFlags());
                        byteBuffer = allocateDirect;
                        bufferInfo = bufferInfo2;
                        q5aVar2 = q5aVar;
                        q5aVar2.r(true, byteBuffer, bufferInfo, -j2);
                    } else {
                        byteBuffer = allocateDirect;
                        bufferInfo = bufferInfo2;
                        q5aVar2 = q5aVar;
                    }
                    mediaExtractor.advance();
                    q5aVar = q5aVar2;
                    allocateDirect = byteBuffer;
                    bufferInfo2 = bufferInfo;
                }
                return;
            }
            throw new IOException("Source track disappeared");
        } finally {
            mediaExtractor.release();
        }
    }

    public static void c(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.setLength(0L);
            randomAccessFile.close();
        } catch (IOException unused) {
        }
        if (file.exists()) {
            file.delete();
        }
    }

    public static int d(MediaExtractor mediaExtractor, boolean z) {
        String str;
        if (z) {
            str = "video/";
        } else {
            str = "audio/";
        }
        for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (string != null && string.startsWith(str)) {
                return i;
            }
        }
        return -1;
    }

    public static void e(q5a q5aVar, sh8 sh8Var, long j) {
        ArrayList arrayList = (ArrayList) sh8Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            q5aVar.r(true, (ByteBuffer) arrayList.get(i), (MediaCodec.BufferInfo) ((ArrayList) sh8Var.c).get(i), -j);
        }
    }
}
