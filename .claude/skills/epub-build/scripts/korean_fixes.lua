-- pandoc 변환이 원고와 다르게 찍는 두 가지를 바로잡는다.
-- 1. smart 확장은 닫는 따옴표 바로 뒤에 조사가 붙으면('가'는) 인용으로 보지 않고
--    여는 따옴표까지 ’로 바꾼다. 어절 첫머리에서 한글 앞에 온 ’는 ‘로 되돌린다.
-- 2. 표 셀의 코드 속 `\|`는 칸 구분과 헷갈리지 않게 적은 `|`다(GitHub 표 문법).
--    pandoc은 역슬래시를 그대로 남기므로 지운다.
local HANGUL = "[\234-\237]"
local BREAK = { Space = true, SoftBreak = true, LineBreak = true }

local function open_quotes(inlines)
  for i, el in ipairs(inlines) do
    if el.t == "Str" and (i == 1 or BREAK[inlines[i - 1].t]) then
      el.text = el.text:gsub("^(%(?)’(" .. HANGUL .. ")", "%1‘%2")
    end
  end
  return inlines
end

local function unescape_pipes(tbl)
  return tbl:walk({ Code = function(c)
    c.text = c.text:gsub("\\|", "|")
    return c
  end })
end

return { { Inlines = open_quotes, Table = unescape_pipes } }
