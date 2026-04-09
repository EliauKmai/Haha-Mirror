package hahamirror;

import java.awt.Dimension;

import javax.media.Buffer;
import javax.media.Controls;
import javax.media.Effect;
import javax.media.Format;
import javax.media.ResourceUnavailableException;
import javax.media.format.RGBFormat;
import javax.media.format.VideoFormat;


/**
 * ������͹
 */
public class E3 implements Effect {

    private static String EffectName = "Effect3"; // ����
    protected RGBFormat inputFormat; // �����ɫ�ʸ��?
    protected RGBFormat outputFormat; // �����ɫ�ʸ��?
    protected Format[] supportedInputFormats; // ����֧�ֵ�������?
    protected Format[] supportedOutputFormats; // ����֧�ֵ�������?

    // ���췽����ʵ��������֧�ֵ��������ɫ��ΪRGBɫ�ʸ�ʽ
    public E3() {
        supportedInputFormats = new Format[]{new RGBFormat()};
        supportedOutputFormats = new Format[]{new RGBFormat()};
    }

    // ʵ��Effect�ӿڼ̳���Codec�ķ�������������֧�ֵ�������?
    @Override
    public Format[] getSupportedInputFormats() {
        // TODO Auto-generated method stub
        return supportedInputFormats;
    }

    // ʵ��Effect�ӿڼ̳���Codec�ķ�������������֧�ֵ�������?
    @Override
    public Format[] getSupportedOutputFormats(Format parm1) {
        // TODO Auto-generated method stub
        if (parm1 == null) {
            return supportedOutputFormats;
        }
        if (!(parm1 instanceof RGBFormat)) {
            return new Format[0];
        }
        // ����ǣ����ݸø�ʽ����һ����������?
        RGBFormat orf = (RGBFormat) parm1.clone();
        return new Format[]{orf};
    }

    // ʵ��Effect�ӿڼ̳���Codec�ķ��������������ý������parm1���õ���������������ý������parm2
    // �÷�����ɱ����Ч�ã�����ý�����ݣ��Ǳ���ĺ��ķ���?
    @Override
    public int process(Buffer parm1, Buffer parm2) {
        // TODO Auto-generated method stub
        // ��ȡ�����ʽ����Ƶ�ֱ���?
        Dimension size = ((VideoFormat) parm1.getFormat()).getSize();
        int inWidth = size.width;
        int inHeight = size.height;
        Object srcData = parm1.getData(); // ��ȡ��������ݶ��������
        // ������������ý�����ݷǺϷ���short[]int[]��ʽ�����س�����Ϣ
        if (!(srcData instanceof byte[])) {
            return this.BUFFER_PROCESSED_FAILED;
        }
        Object outputData = null; // parm2.getData();
        if (outputData != null) {
            if (!(srcData instanceof byte[])) {
                return this.BUFFER_PROCESSED_FAILED;
            }
        }
        outputData = this.hMirror((byte[]) srcData, inWidth, inHeight);

        parm2.setData(outputData);

        int inLength = parm1.getLength(); // ��������ݵĳ���?
        int inOffset = parm1.getOffset(); // ƫ����
        // �������ý�����ݵĸ��?
        parm2.setFormat(parm1.getFormat());
        // �������ý�����ݵĳ��Ⱥ�ƫ����?
        parm2.setLength(inLength);
        parm2.setOffset(inOffset);
        // �������ݴ���ɹ������Ϣ
        return this.BUFFER_PROCESSED_OK;

    }

    // ʵ��Effect�ӿڼ̳���Codec�ķ��������ش�������ݸ��?
    @Override
    public Format setInputFormat(Format parm1) {
        // TODO Auto-generated method stub
        inputFormat = (RGBFormat) parm1;
        return (Format) inputFormat;
    }

    // ʵ��Effect�ӿڼ̳���Codec�ķ��������ش��������ݸ�ʽ
    @Override
    public Format setOutputFormat(Format parm1) {
        // TODO Auto-generated method stub
        outputFormat = (RGBFormat) parm1;
        return (Format) outputFormat;
    }

    @Override
    public void close() {
        // TODO Auto-generated method stub
    }

    // ��������
    @Override
    public String getName() {
        // TODO Auto-generated method stub
        return EffectName;
    }

    @Override
    public void open() throws ResourceUnavailableException {
        // TODO Auto-generated method stub
    }

    @Override
    public void reset() {
        // TODO Auto-generated method stub
    }

    @Override
    public Object getControl(String parm1) {
        // TODO Auto-generated method stub
        try {
            Class cls = Class.forName(parm1);
            Object[] cs = this.getControls();
            for (int i = 0; i < cs.length; i++) {
                if (cls.isInstance(cs[i])) {
                    return cs[i];
                }
            }
            return null;
        } catch (Exception err) {
            // TODO: handle exception
            return null;
        }

    }

    @Override
    public Object[] getControls() {
        // TODO Auto-generated method stub
        return new Controls[0];
    }

    public byte[] hMirror(byte[] srcData, int w, int h) {

        int cenX = w / 2;
        int cenY = h / 2;
        int radius = 0;
        int tX = 0;
        int tY = 0;
        int oldX = 0; // ��x����
        int oldY = 0; // ��y����

        double distance = 0;

        radius = Math.max(cenX, cenY);

        byte[] tempData = (byte[]) srcData.clone();
        int length = srcData.length;
        // i�������ص�x���꣬j�������ص�y����
	 /*public class Effect3 implements Runnable{
		 static Effect3 instence=new Effect3();
		public void run(){*/

        for (int j = 0; j < h; j++) {
            for (int i = 0; i < w; i++) {

                tX = i - cenX;
                tY = j - cenY;
                distance = Math.sqrt(Math.pow(tX, 2) + Math.pow(tY, 2));

                if (distance < radius) {
                    oldX = cenX + (int) ((i - cenX) * distance / radius);
                    oldY = j;
                } else {
                    oldX = i;
                    oldY = j;
                }

                // ���ڲ�ȡ���ڽ��ҶȲ�ֵ������ֱ���������������˫���Բ�ֵ�����뱣��С������������ǰ��������������Ĳ�ֵ����Ϊ���������ص�Ȩ��
                // ����ά����ת��Ϊһά������±�?3���ֽڶ�Ӧ3����ɫ����
                int tempLocation1 = i * 3 + j * w * 3; // tempLocation1���������һά�±�?
                int tempLocation2 = i * 3 + 1 + j * w * 3;
                int tempLocation3 = i * 3 + 2 + j * w * 3;
                int srcLocation1 = oldX * 3 + oldY * w * 3;// srcLocation1�Ǿ������һά�±�?
                int srcLocation2 = oldX * 3 + 1 + oldY * w * 3;
                int srcLocation3 = oldX * 3 + 2 + oldY * w * 3;
                // ���ڲ������ڽ��ҶȲ�ֵ������ֱ�ӰѾ�������ɫ����������
                // �������˫���Բ�ֵ��Ҫ�þ������ǰ��������������Ĳ�ֵ���������ɫ�ļ�Ȩ��
                if ((tempLocation1 <= length) && (tempLocation2 <= length)
                        && (tempLocation3 <= length)
                        && (srcLocation1 <= length) && (srcLocation2 <= length)
                        && (srcLocation3 <= length)) {

                    tempData[tempLocation1] = srcData[srcLocation1];
                    tempData[tempLocation2] = srcData[srcLocation2];
                    tempData[tempLocation3] = srcData[srcLocation3];

                }

            }
        }

			
	 
/*
	public static Void main(String[] args){
		Thread t1=new Thread(instace);
		Thread t2=new Thread (instance);
		t1.start();
		t2.start();
		while(t1.isAlive()||t2.isAlive()){
		}
		System.out.println(x);
		}
	}*/
        return tempData;
    }

}
