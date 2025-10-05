package wcl;

import java.util.Map;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержит сгенерированную и другую информацию об WCL 4
 */
public class WCL {
	private WCL(){}

	/* Сгенерировано на сайте: https://woowz11.github.io/woowzsite/wcl-java */

	/**
	 * Версия WCL
	 */
	public static final int Version = 4;


	/* ===================================================== */


	/**
	 * WCL содержит в себе комментарии для JavaDoc?
	 */
	public static final boolean JavaDoc = true;
	/**
	 * WCL содержит в себе комментарии?
	 */
	public static final boolean Comments = true;
	/**
	 * WCL использует больше пробелов для красоты кода?<br>Если true: <code>...{ this.x = x; }</code> иначе <code>...{this.x=x;}</code>
	 */
	public static final boolean Spaces = true;
	/**
	 * Функции в WCL с маленькой буквы?<br>Если true: {@code Vector2f.set} иначе {@code Vector2f.Set}
	 */
	public static final boolean Lowercase = false;
	/**
	 * Классы содержат классы теги?<br>Если true: <code>public class Vector2f extends Vector2 {...</code> иначе <code>public class Vector2f {...</code>
	 */
	public static final boolean Tags = true;


	/* ===================================================== */


	/**
	 * WCL содержит вектора?
	 */
	public static final boolean Vector = true;
	/**
	 * Вектора содержат Set?
	 */
	public static final boolean Vector_Set = true;
	/**
	 * Вектора содержат Get?
	 */
	public static final boolean Vector_Get = true;
	/**
	 * Вектора содержат Clear?
	 */
	public static final boolean Vector_Clear = true;
	/**
	 * Вектора содержат Clone?
	 */
	public static final boolean Vector_Clone = true;
	/**
	 * Вектора содержат математику?
	 */
	public static final boolean Vector_Math = true;
	/**
	 * Вектора содержат более сложную математику?
	 */
	public static final boolean Vector_MathHard = true;

	/* ----------------------------------------------------- */

	/**
	 * Данные в векторах пишутся с большой буквы<br>Если true: {@code X},{@code Y},{@code Z} иначе {@code x},{@code y},{@code z}
	 */
	public static final boolean Vector_BigSymbols = false;
	/**
	 * Строгие данные в векторе<br>Если true: {@code Vector2f.Set((double)5);} ← <span style="color:red">Ошибка</span> иначе {@code Vector2f.Set((double)5);} ← <span style="color:lime">Нет ошибки</span>
	 */
	public static final boolean Vector_Strictly = false;
	/**
	 * Кол-во создаваемых векторов<br>Минимум: 2, Максимум: 23
	 */
	public static final int Vector_Count = 4;
	/**
	 * Так же создавать вектора с типом данных {@code long}
	 */
	public static final boolean Vector_Long = true;
	/**
	 * Константы векторов
	 */
	public static final Map<String, Integer> Vector_Constants = Map.of("ZERO", 0, "ONE", 1, "PLUS", 1, "MINUS", -1);
	/**
	 * Функция Set в векторе поддерживает вариант установки данных через число?<br>Если true: {@code Vector2f.Set2(3);} или {@code Vector2f.SetY(3);} иначе только {@code Vector2f.SetY(3);}
	 */
	public static final boolean Vector_Set_Number = true;
	/**
	 * Математические функции вектора содержат функции по типу {@code Sub}, {@code Div}?<br><i>Которые можно заменить {@code Add}, {@code Mul}</i>
	 */
	public static final boolean Vector_Math_Negative = true;
}