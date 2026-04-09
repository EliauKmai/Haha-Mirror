package hahamirror;
 
import javax.media.*;
import javax.media.Effect;
import javax.media.format.*;
import javax.media.Buffer;

public class E5 implements Effect {
	private static String EffectName = "NegativeEffect"; // 类名
	protected RGBFormat inputFormat; // 输入的RGB 色彩格式
	protected RGBFormat outputFormat; // 输出的RGB 色彩格式
	protected Format[] supportedInputFormats; // 所有支持的输入格式
	protected Format[] supportedOutputFormats; // 所有支持的输出格式
	// 构造方法，实例化所有支持的输入输出色彩为RGB 色彩格式
 
	public E5() {
		supportedInputFormats = new Format[] { new RGBFormat() };
		supportedOutputFormats = new Format[] { new RGBFormat() };
	}
 
	// 实现Effect 接口继承自Codec 的方法，返回所有支持的输入格式
	public Format[] getSupportedInputFormats() {
		/** @todo Implement this javax.media.Codec method */
		// throw new java.lang.UnsupportedOperationException("Method
		// getSupportedInputFormats() not yet implemented.");
		return supportedInputFormats;
	}
 
	// 实现Effect 接口继承自Codec 的方法，返回所有支持的输出格式
	public Format[] getSupportedOutputFormats(Format parm1) {
		/** @todo Implement this javax.media.Codec method */
		// throw new java.lang.UnsupportedOperationException("Method
		// getSupportedOutputFormats() not yet implemented.");
		// 如果传入的Format 对象parm1 不是GRBFormat 实例，则返回默认的RGBFormat 格式对象
		if (parm1 == null)
			return supportedOutputFormats;
		if (!(parm1 instanceof RGBFormat))
			return new Format[0];
		// 如果是，根据该格式返回一个对象引用
		RGBFormat irf = (RGBFormat) parm1;
		RGBFormat orf = (RGBFormat) parm1.clone();
		return new Format[] { orf };
	}
 
	// 实现Effect 接口继承自Codec 的方法，返回传入的数据格式
	public Format setInputFormat(Format parm1) {
		/** @todo Implement this javax.media.Codec method */
		// throw new java.lang.UnsupportedOperationException("Method
		// setInputFormat() not yet implemented.");
		inputFormat = (RGBFormat) parm1;
		return (Format) inputFormat;
	}
 
	// 实现Effect 接口继承自Codec 的方法，返回传入的数据格式
	public Format setOutputFormat(Format parm1) {
		/** @todo Implement this javax.media.Codec method */
		// throw new java.lang.UnsupportedOperationException("Method
		// setOutputFormat() not yet implemented.");
		outputFormat = (RGBFormat) parm1;
		return (Format) outputFormat;
	}
 
	// 不一定要实现的两个方法，仅仅满足getXXX，setXXX 的对称性
	public Format getInputFormat() {
		return inputFormat;
	}
 
	public Format getOutputFormat() {
		return outputFormat;
	}
 
	// 实现Effect 接口继承自Codec 的方法，处理输入的媒体数据parm1，得到经处理的输出的媒体数据parm2
	// 该方法完成本类的效用，处理媒体数据，达到使色彩反色输出的处理效果
	// 是本类的核心方法
	public int process(Buffer parm1, Buffer parm2) {
		/** @todo Implement this javax.media.Codec method */
		// throw new java.lang.UnsupportedOperationException("Method process()
		// not yet implemented.");
		Object o1 = parm1.getData(); // 获得输入的数据对象的引用
		int inLength = parm1.getLength(); // 输入的数据的长度
		int inOffset = parm1.getOffset(); // 偏移量
		// 如果输入输出的媒体数据非合法的short[] int[]形式，返回出错信息
		if (!(o1 instanceof short[]) && !(o1 instanceof int[])&& !(o1 instanceof byte[]))
			return this.BUFFER_PROCESSED_FAILED;
		Object o2 = parm2.getData();
		if (o2 != null) {
			if (!(o2 instanceof short[]) && !(o2 instanceof int[])&& !(o1 instanceof byte[]))
				return this.BUFFER_PROCESSED_FAILED;
		} else {
			// 根据输入的数据长度，设置输出的数据长度
			if (o1 instanceof short[])
				parm2.setData(new short[inLength]);
			else if (o1 instanceof int[])
				parm2.setData(new int[inLength]);
			else
				parm2.setData(new byte[inLength]);
			o2 = parm2.getData();
		}
		// 根据输入的数据偏移量，设置输出的数据偏移量
		int outOffset = parm2.getOffset();
		if (o1 instanceof short[]) {
			short[] inData = (short[]) o1;
			short[] outData = (short[]) o2;
			// 处理输入的媒体数据，似的色彩反色，并将数据放入输出的媒体数据对象中
			for (int i = 0; i < inLength; i++)
				outData[outOffset++] = (short) ~inData[inOffset++];
		} else if (o1 instanceof int[]){
			int[] inData = (int[]) o1;
			int[] outData = (int[]) o2;
			for (int i = 0; i < inLength; i++)
				outData[outOffset++] = ~inData[inOffset++];
		}else {
			byte[] inData = (byte[]) o1;
			byte[] outData = (byte[]) o2;
			for (int i = 0; i < inLength; i++)
				outData[outOffset++] = (byte)~inData[inOffset++];
		}
		// 设置输出媒体数据的格式
		parm2.setFormat(outputFormat);
		// 设置输出媒体数据的长度和偏移
		parm2.setLength(inLength);
		parm2.setOffset(0);
		// 返回数据处理成功完成信息
		return this.BUFFER_PROCESSED_OK;
	}
 
	// 返回类名
	public String getName() {
		/** @todo Implement this javax.media.PlugIn method */
		// throw new java.lang.UnsupportedOperationException("Method getName()
		// not yet implemented.");
		return EffectName;
	}
 
	// 以下的方法不一定要求实现，这些方法是Effect 接口的父类的上层类
	// 如javax.media.Controls、javax.media.PlugIn 的方法
	public void open() throws javax.media.ResourceUnavailableException {
		/** @todo Implement this javax.media.PlugIn method */
		// throw new java.lang.UnsupportedOperationException("Method open() not
		// yet implemented.");
	}
 
	public void close() {
		/** @todo Implement this javax.media.PlugIn method */
		// throw new java.lang.UnsupportedOperationException("Method close() not
		// yet implemented.");
	}
 
	public void reset() {
		/** @todo Implement this javax.media.PlugIn method */
		// throw new java.lang.UnsupportedOperationException("Method reset() not
		// yet implemented.");
	}
 
	public Object[] getControls() {
		/** @todo Implement this javax.media.Controls method */
		// throw new java.lang.UnsupportedOperationException("Method
		// getControls() not yet implemented.");
		return new Controls[0];
	}
 
	public Object getControl(String parm1) {
		/** @todo Implement this javax.media.Controls method */
		// throw new java.lang.UnsupportedOperationException("Method
		// getControl() not yet implemented.");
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
			return null;
		}
	}
}